package com.ornek.raven.handlers;

import com.ornek.raven.config.ConfigManager;
import com.ornek.raven.gui.ClickGUI;
import com.ornek.raven.module.ModuleManager;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.level.LevelEvent;
import org.lwjgl.glfw.GLFW;

public class EventHandler {

    private static int tickCounter = 0;
    private static final int CONFIG_SAVE_INTERVAL = 6000; // 5 dakikada bir kaydet

    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.screen != null) return;

        if (event.getAction() == GLFW.GLFW_PRESS) {
            // V key for GUI
            if (event.getKey() == GLFW.GLFW_KEY_V) {
                mc.setScreen(new ClickGUI());
                return;
            }

            // Module keybinds
            ModuleManager.onKeyPress(event.getKey());
        }
    }

    @SubscribeEvent
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.START) return;
        
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        // Update modules
        ModuleManager.onUpdate();

        // Auto-save config
        tickCounter++;
        if (tickCounter >= CONFIG_SAVE_INTERVAL) {
            ConfigManager.saveConfig();
            tickCounter = 0;
        }
    }

    @SubscribeEvent
    public static void onWorldUnload(LevelEvent.Unload event) {
        // Save config when leaving world
        ConfigManager.saveConfig();
        System.out.println("[EventHandler] Config saved on world unload");
    }
}
