package com.ornek.raven.module.modules;

import com.ornek.raven.module.Category;
import com.ornek.raven.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraftforge.event.entity.living.LivingKnockBackEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class AntiKnockback extends Module {

    public int knockbackReduction = 100; // 0-100 arası (100 = tam koruma)

    public AntiKnockback() {
        super("AntiKnockback", 0, Category.COMBAT);
    }

    @Override
    public void onEnable() {
        System.out.println("[AntiKnockback] Enabled - KB Reduction: " + knockbackReduction + "%");
    }

    @Override
    public void onDisable() {
        System.out.println("[AntiKnockback] Disabled");
    }

    @Override
    public void onUpdate() {
    }

    @SubscribeEvent
    public void onKnockback(LivingKnockBackEvent event) {
        if (!isEnabled()) return;

        Minecraft mc = Minecraft.getInstance();
        if (event.getEntity() == mc.player) {
            // Reduce knockback based on percentage
            float reduction = knockbackReduction / 100.0f;

            if (knockbackReduction >= 100) {
                // Full protection
                event.setCanceled(true);
            } else {
                // Partial reduction
                event.setStrength(event.getStrength() * (1.0f - reduction));
            }
        }
    }
}