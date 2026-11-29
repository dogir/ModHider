package ru.modhider.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.gui.screen.GameMenuScreen;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.text.Text;
import org.lwjgl.glfw.GLFW;
import ru.modhider.config.ModHiderConfig;

public class ModHiderClient implements ClientModInitializer {
    private static KeyBinding toggleKey;

    @Override
    public void onInitializeClient() {
        ModHiderConfig.load();
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.modhider.toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_H,
                "category.modhider"
        ));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                if (client.currentScreen instanceof GameMenuScreen) {
                    boolean enabled = !ModHiderConfig.isEnabled();
                    ModHiderConfig.setEnabled(enabled);
                    if (client.player != null) {
                        client.player.sendMessage(Text.translatable(enabled
                                ? "message.modhider.enabled" : "message.modhider.disabled"), true);
                    }
                }
            }
        });
    }
}
