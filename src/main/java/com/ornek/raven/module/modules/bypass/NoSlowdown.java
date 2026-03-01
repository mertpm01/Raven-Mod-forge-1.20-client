package com.ornek.raven.module.modules.bypass;

import com.ornek.raven.module.Category;
import com.ornek.raven.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public class NoSlowdown extends Module {

    private static final Minecraft mc = Minecraft.getInstance();

    public NoSlowdown() {
        super("NoSlowdown", 0, Category.BYPASS);
    }

    @Override
    public void onEnable() {
        System.out.println("[NoSlowdown] Enabled");
    }

    @Override
    public void onDisable() {
        System.out.println("[NoSlowdown] Disabled");
    }

    @Override
    public void onUpdate() {
        if (mc.player == null) return;

        if (mc.player.isUsingItem()) {
            Vec3 vel = mc.player.getDeltaMovement();
            
            // İnsan benzeri hız çarpanı (4.8-5.2 arası)
            double multiplier = BypassUtil.humanize(5.0, 0.04);
            
            mc.player.setDeltaMovement(
                    vel.x * multiplier,
                    vel.y,
                    vel.z * multiplier
            );
        }
    }
}
