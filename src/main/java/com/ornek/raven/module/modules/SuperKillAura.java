package com.ornek.raven.module.modules;

import com.ornek.raven.module.Category;
import com.ornek.raven.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;

import java.util.Comparator;
import java.util.List;

public class SuperKillAura extends Module {
    private static final double RANGE = 6.0;

    // Ayarlanabilir değerler (GUI'den değiştirilebilir)
    public int attackSpeed = 5;      // 1-20 arası (1 = en hızlı, 20 = en yavaş)
    public int maxTargets = 3;       // 1-10 arası

    private int attackCooldown = 0;

    public SuperKillAura() {
        super("SuperKillAura", 0, Category.COMBAT);
    }

    @Override
    public void onEnable() {
        System.out.println("[SuperKillAura] Enabled - Multi-target attacks!");
    }

    @Override
    public void onDisable() {
        System.out.println("[SuperKillAura] Disabled");
    }

    @Override
    public void onUpdate() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null || mc.gameMode == null) return;

        if (attackCooldown > 0) {
            attackCooldown--;
            return;
        }

        AABB searchBox = mc.player.getBoundingBox().inflate(RANGE);
        List<LivingEntity> entities = mc.level.getEntitiesOfClass(LivingEntity.class, searchBox);

        entities.sort(Comparator.comparingDouble(e -> mc.player.distanceToSqr(e)));

        int attacked = 0;
        for (LivingEntity entity : entities) {
            if (entity != mc.player && entity.isAlive() && !entity.isSpectator()) {
                mc.gameMode.attack(mc.player, entity);
                mc.player.swing(InteractionHand.MAIN_HAND);

                attacked++;

                // Kullanıcı tarafından belirlenen maksimum hedef sayısı
                if (attacked >= maxTargets) break;
            }
        }

        if (attacked > 0) {
            mc.player.resetAttackStrengthTicker();
            attackCooldown = attackSpeed; // Kullanıcı tarafından belirlenen hız
        }
    }
}