package com.example.client;

import com.example.ExampleMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;

public class ExampleModClient implements ClientModInitializer {
	public static KeyBinding OPEN_MENU_KEY;

	@Override
	public void onInitializeClient() {
		// Register keybinding: P opens/closes the menu
		OPEN_MENU_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding(
			"key." + ExampleMod.MOD_ID + ".open_menu",
			InputUtil.Type.KEYSYM,
			GLFW.GLFW_KEY_P,
			"category." + ExampleMod.MOD_ID + ".controls"
		));

		// Listen for the key press on the client tick and open/close the screen
		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (OPEN_MENU_KEY.wasPressed()) {
				MinecraftClient mc = client;
				if (mc.currentScreen instanceof ExampleScreen) {
					mc.setScreen(null); // close
				} else {
					mc.setScreen(new ExampleScreen()); // open
				}
			}
		});
	}
}
