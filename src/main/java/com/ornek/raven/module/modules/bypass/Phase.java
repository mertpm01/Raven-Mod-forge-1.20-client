package com.ornek.raven.module.modules.bypass;

import com.ornek.raven.module.Category;
import com.ornek.raven.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public class Phase extends Module {

    public Phase() {
        super("Phase", 0, Category.BYPASS);
    }

    @Override
    public void onEnable() {
        System.out.println("[Phase] Enabled");
    }

    @Override
    public void onDisable() {
        System.out.println("[Phase] Disabled");
    }

    @Override
    public void onUpdate() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;

        if (mc.player.horizontalCollision) {
            Vec3 lookAngle = mc.player.getLookAngle();
            mc.player.setPos(
                    mc.player.getX() + lookAngle.x * 0.1,
                    mc.player.getY(),
                    mc.player.getZ() + lookAngle.z * 0.1
            );
        }
    }
}