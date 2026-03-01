package com.ornek.raven.module.modules;

import com.ornek.raven.module.Category;
import com.ornek.raven.module.Module;
import net.minecraft.client.Minecraft;

public class Fly extends Module {
    private static final float FLY_SPEED = 0.15f;

    public Fly() {
        super("Fly", 0, Category.MOVEMENT);
    }

    @Override
    public void onEnable() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) {
            mc.player.getAbilities().flying = true;
            mc.player.getAbilities().mayfly = true;
            mc.player.onUpdateAbilities();
            System.out.println("[Fly] Enabled");
        }
    }

    @Override
    public void onDisable() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null && !mc.player.isCreative() && !mc.player.isSpectator()) {
            mc.player.getAbilities().flying = false;
            mc.player.getAbilities().mayfly = false;
            mc.player.onUpdateAbilities();
            System.out.println("[Fly] Disabled");
        }
    }

    @Override
    public void onUpdate() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        // Maintain fly ability
        if (!mc.player.getAbilities().flying && !mc.player.isCreative() && !mc.player.isSpectator()) {
            mc.player.getAbilities().flying = true;
            mc.player.onUpdateAbilities();
        }

        // Set fly speed
        mc.player.getAbilities().setFlyingSpeed(FLY_SPEED);
    }
}