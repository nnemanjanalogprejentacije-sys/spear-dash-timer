package com.spearcue;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import me.shedaniel.autoconfig.annotation.ConfigEntry;

/**
 * Settings, saved to config/spear_dash_timer.json and editable in-game
 * (Mod Menu -> Spear Dash Timer -> the settings button).
 *
 * Colors are RGB values (the color picker handles them for you).
 */
@Config(name = SpearDashTimerClient.MOD_ID)
public class SpearDashTimerConfig implements ConfigData {

	public boolean enabled = true;

	@ConfigEntry.Gui.Tooltip
	public boolean requireChargedAttack = false;

	// 100 = normal Minecraft text size. Default is smaller.
	@ConfigEntry.BoundedDiscrete(min = 25, max = 400)
	public int textScalePercent = 80;

	// Offsets from the center of the screen (the crosshair), in GUI pixels.
	@ConfigEntry.BoundedDiscrete(min = -300, max = 300)
	public int offsetX = 0;

	@ConfigEntry.BoundedDiscrete(min = -300, max = 300)
	public int offsetY = 12;

	@ConfigEntry.ColorPicker
	public int holdTextColor = 0xFFFF00;      // yellow

	@ConfigEntry.ColorPicker
	public int holdOutlineColor = 0x000000;   // black

	@ConfigEntry.ColorPicker
	public int nowTextColor = 0x00FF00;       // green

	@ConfigEntry.ColorPicker
	public int nowOutlineColor = 0x000000;    // black
}
