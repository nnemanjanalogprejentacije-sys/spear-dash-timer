package com.spearcue;

import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.resources.Identifier;

public class SpearDashTimerClient implements ClientModInitializer {
	public static final String MOD_ID = "spear_dash_timer";

	@Override
	public void onInitializeClient() {
		AutoConfig.register(SpearDashTimerConfig.class, GsonConfigSerializer::new);

		// Draw our text right after the crosshair.
		HudElementRegistry.attachElementAfter(
				VanillaHudElements.CROSSHAIR,
				Identifier.fromNamespaceAndPath(MOD_ID, "dash_timer"),
				(graphics, tickCounter) -> DashTimer.render(graphics)
		);
	}

	public static SpearDashTimerConfig config() {
		return AutoConfig.getConfigHolder(SpearDashTimerConfig.class).getConfig();
	}
}
