package com.spearcue;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

/**
 * Timeline, measured in real time from the moment the dash starts:
 *
 *   0   - 225 ms : nothing shown
 *   225 - 250 ms : "Hold"  (yellow by default)
 *   250 - 300 ms : "Now"   (green by default)
 *   300 ms       : text disappears
 *
 * A new successful dash restarts the timeline from 0.
 */
public final class DashTimer {
	private static final long HOLD_START_MS = 225;
	private static final long NOW_START_MS = 250;
	private static final long END_MS = 300;

	private static final ResourceKey<Enchantment> LUNGE =
			ResourceKey.create(Registries.ENCHANTMENT, Identifier.withDefaultNamespace("lunge"));

	/** System.nanoTime() of the last dash, or -1 when nothing is running. */
	private static volatile long startNanos = -1L;

	private DashTimer() {
	}

	/** Called (from the mixin) right after the player jabs with a spear. */
	public static void onJab(LocalPlayer player) {
		if (isLungeDash(player)) {
			startNanos = System.nanoTime();
		}
	}

	/**
	 * Mirrors the vanilla Lunge rules (1.21.11): the jab must be done with a spear that has Lunge,
	 * and the player must not be riding something, gliding with an elytra, or in water.
	 */
	private static boolean isLungeDash(LocalPlayer player) {
		if (player.isSpectator()) {
			return false;
		}

		ItemStack stack = player.getMainHandItem();
		if (!stack.has(DataComponents.PIERCING_WEAPON)) {
			return false;
		}

		if (player.isPassenger() || player.isFallFlying() || player.isInWater()) {
			return false;
		}

		return lungeLevel(player, stack) > 0;
	}

	private static int lungeLevel(LocalPlayer player, ItemStack stack) {
		var lookup = player.level().registryAccess().lookup(Registries.ENCHANTMENT);
		if (lookup.isEmpty()) {
			return 0;
		}

		var holder = lookup.get().get(LUNGE);
		if (holder.isEmpty()) {
			return 0;
		}

		return EnchantmentHelper.getItemEnchantmentLevel(holder.get(), stack);
	}

	/** Draws the "Hold" / "Now" text. Called every frame by the HUD. */
	public static void render(GuiGraphics graphics) {
		long start = startNanos;
		if (start < 0L) {
			return;
		}

		SpearDashTimerConfig config = SpearDashTimerClient.config();
		if (!config.enabled) {
			return;
		}

		long elapsedMs = (System.nanoTime() - start) / 1_000_000L;
		if (elapsedMs >= END_MS) {
			startNanos = -1L;
			return;
		}
		if (elapsedMs < HOLD_START_MS) {
			return;
		}

		boolean hold = elapsedMs < NOW_START_MS;
		String text = hold ? "Hold" : "Now";
		int textColor = 0xFF000000 | (hold ? config.holdTextColor : config.nowTextColor);
		int outlineColor = 0xFF000000 | (hold ? config.holdOutlineColor : config.nowOutlineColor);

		Font font = Minecraft.getInstance().font;
		float scale = config.textScalePercent / 100.0f;
		float centerX = graphics.guiWidth() / 2.0f + config.offsetX;
		float topY = graphics.guiHeight() / 2.0f + config.offsetY;

		graphics.pose().pushMatrix();
		graphics.pose().translate(centerX, topY);
		graphics.pose().scale(scale, scale);

		int x = -font.width(text) / 2;
		for (int dx = -1; dx <= 1; dx++) {
			for (int dy = -1; dy <= 1; dy++) {
				if (dx != 0 || dy != 0) {
					graphics.drawString(font, text, x + dx, dy, outlineColor, false);
				}
			}
		}
		graphics.drawString(font, text, x, 0, textColor, false);

		graphics.pose().popMatrix();
	}
}
