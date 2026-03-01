package com.ornek.raven.module.modules;

import com.ornek.raven.module.Category;
import com.ornek.raven.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;

public class NoFall extends Module {
    private static final float FALL_DISTANCE_THRESHOLD = 3.0f;

    public NoFall() {
        super("NoFall", 0, Category.PLAYER);
    }

    @Override
    public void onEnable() {
        System.out.println("[NoFall] Enabled");
    }

    @Override
    public void onDisable() {
        System.out.println("[NoFall] Disabled");
    }

    @Override
    public void onUpdate() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.getConnection() == null) return;

        // Send ground packet when falling
        if (mc.player.fallDistance > FALL_DISTANCE_THRESHOLD) {
            mc.getConnection().send(new ServerboundMovePlayerPacket.StatusOnly(true));
            mc.player.fallDistance = 0;
        }
    }
}