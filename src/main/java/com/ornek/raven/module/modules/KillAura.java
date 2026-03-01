package com.ornek.raven.module.modules;

import com.ornek.raven.module.Category;
import com.ornek.raven.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.AABB;
import org.lwjgl.glfw.GLFW;

import java.util.Comparator;
import java.util.List;

public class KillAura extends Module {
    private int attackCooldown = 0;
    private static final int ATTACK_DELAY = 8; // 8 ticks = 0.4 seconds
    private static final double RANGE = 4.0;

    public KillAura() {
        super("KillAura", GLFW.GLFW_KEY_K, Category.COMBAT);
    }

    @Override
    public void onEnable() {
        System.out.println("[KillAura] Enabled");
    }

    @Override
    public void onDisable() {
        System.out.println("[KillAura] Disabled");
    }

    @Override
    public void onUpdate() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        if (attackCooldown > 0) {
            attackCooldown--;
            return;
        }

        AABB searchBox = mc.player.getBoundingBox().inflate(RANGE);
        List<LivingEntity> entities = mc.level.getEntitiesOfClass(LivingEntity.class, searchBox);

        // Sort by distance (closest first)
        entities.sort(Comparator.comparingDouble(e -> mc.player.distanceToSqr(e)));

        for (LivingEntity entity : entities) {
            if (entity != mc.player && entity.isAlive() && !entity.isSpectator()) {
                // Attack
                mc.gameMode.attack(mc.player, entity);
                mc.player.swing(InteractionHand.MAIN_HAND);

                // Reset vanilla cooldown
                mc.player.resetAttackStrengthTicker();

                // Set custom cooldown
                attackCooldown = ATTACK_DELAY;

                break;
            }
        }
    }
}