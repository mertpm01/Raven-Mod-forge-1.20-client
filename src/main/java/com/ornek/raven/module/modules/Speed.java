package com.ornek.raven.module.modules;

import com.ornek.raven.module.Category;
import com.ornek.raven.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public class Speed extends Module {
    private static final double SPEED_MULTIPLIER = 1.8;

    public Speed() {
        super("Speed", 0, Category.MOVEMENT);
    }

    @Override
    public void onEnable() {
        System.out.println("[Speed] Enabled");
    }

    @Override
    public void onDisable() {
        System.out.println("[Speed] Disabled");
    }

    @Override
    public void onUpdate() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        Vec3 velocity = mc.player.getDeltaMovement();

        // Only boost horizontal movement when on ground
        if (mc.player.onGround()) {
            double horizontalSpeed = Math.sqrt(velocity.x * velocity.x + velocity.z * velocity.z);

            if (horizontalSpeed > 0.1) {
                mc.player.setDeltaMovement(
                        velocity.x * SPEED_MULTIPLIER,
                        velocity.y,
                        velocity.z * SPEED_MULTIPLIER
                );
            }
        }
    }
}