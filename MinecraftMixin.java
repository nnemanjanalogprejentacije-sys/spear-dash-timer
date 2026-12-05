package com.spearcue.mixin;

import com.spearcue.DashTimer;
import com.spearcue.SpearDashTimerClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Minecraft#startAttack() is what runs when you left-click. For a spear it performs the jab
 * (and returns true). We note whether your attack bar was full before the click, then, once the
 * jab has happened, ask DashTimer whether it was a real Lunge dash.
 */
@Mixin(Minecraft.class)
public abstract class MinecraftMixin {

	@Unique
	private boolean spearDashTimer$wasCharged = true;

	@Inject(method = "startAttack", at = @At("HEAD"))
	private void spearDashTimer$beforeAttack(CallbackInfoReturnable<Boolean> cir) {
		LocalPlayer player = ((Minecraft) (Object) this).player;
		this.spearDashTimer$wasCharged = player != null && player.getAttackStrengthScale(0.0F) >= 1.0F;
	}

	@Inject(method = "startAttack", at = @At("RETURN"))
	private void spearDashTimer$afterAttack(CallbackInfoReturnable<Boolean> cir) {
		Boolean attacked = cir.getReturnValue();
		if (attacked == null || !attacked) {
			return;
		}

		LocalPlayer player = ((Minecraft) (Object) this).player;
		if (player == null) {
			return;
		}

		if (SpearDashTimerClient.config().requireChargedAttack && !this.spearDashTimer$wasCharged) {
			return;
		}

		DashTimer.onJab(player);
	}
}
