package com.ornek.raven.module.modules;

import com.ornek.raven.module.Category;
import com.ornek.raven.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public class SpiderMan extends Module {
    private static final double CLIMB_SPEED = 0.2;
    private static final double SWING_SPEED = 0.5;

    public SpiderMan() {
        super("SpiderMan", 0, Category.MOVEMENT);
    }

    @Override
    public void onEnable() {
        System.out.println("[SpiderMan] Web-slinging enabled!");
    }

    @Override
    public void onDisable() {
        System.out.println("[SpiderMan] Web-slinging disabled");
    }

    @Override
    public void onUpdate() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        // Wall climbing
        if (mc.player.horizontalCollision) {
            if (mc.options.keyJump.isDown()) {
                mc.player.setDeltaMovement(
                        mc.player.getDeltaMovement().x,
                        CLIMB_SPEED,
                        mc.player.getDeltaMovement().z
                );
                mc.player.fallDistance = 0;
            } else {
                if (mc.player.getDeltaMovement().y < 0) {
                    mc.player.setDeltaMovement(
                            mc.player.getDeltaMovement().x,
                            0,
                            mc.player.getDeltaMovement().z
                    );
                }
            }
        }

        // Web swing
        if (mc.options.keyShift.isDown() && mc.options.keyUp.isDown()) {
            Vec3 lookAngle = mc.player.getLookAngle();
            mc.player.setDeltaMovement(
                    mc.player.getDeltaMovement().add(
                            lookAngle.x * SWING_SPEED * 0.1,
                            lookAngle.y * SWING_SPEED * 0.05,
                            lookAngle.z * SWING_SPEED * 0.1
                    )
            );
        }

        // Wall jump
        if (mc.player.horizontalCollision && mc.options.keyJump.isDown() && mc.player.onGround()) {
            Vec3 lookAngle = mc.player.getLookAngle();
            mc.player.setDeltaMovement(
                    -lookAngle.x * 0.5,
                    0.42,
                    -lookAngle.z * 0.5
            );
        }
    }
}