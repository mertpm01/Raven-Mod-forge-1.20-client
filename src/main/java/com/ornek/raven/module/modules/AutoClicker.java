package com.ornek.raven.module.modules;

import com.ornek.raven.module.Category;
import com.ornek.raven.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.world.InteractionHand;

import java.util.Random;

public class AutoClicker extends Module {

    public int minCPS = 10;
    public int maxCPS = 15;

    private int clickDelay = 0;
    private final Random random = new Random();

    public AutoClicker() {
        super("AutoClicker", 0, Category.COMBAT);
    }

    @Override
    public void onEnable() {
        System.out.println("[AutoClicker] Enabled - CPS: " + minCPS + "-" + maxCPS);
    }

    @Override
    public void onDisable() {
        System.out.println("[AutoClicker] Disabled");
    }

    @Override
    public void onUpdate() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.level == null) return;

        // Only click when attack button is held
        if (!mc.options.keyAttack.isDown()) {
            clickDelay = 0;
            return;
        }

        if (clickDelay > 0) {
            clickDelay--;
            return;
        }

        // Perform click
        if (mc.hitResult != null && mc.crosshairPickEntity != null) {
            mc.gameMode.attack(mc.player, mc.crosshairPickEntity);
            mc.player.swing(InteractionHand.MAIN_HAND);
        } else {
            mc.player.swing(InteractionHand.MAIN_HAND);
        }

        // Calculate random delay based on CPS
        int averageCPS = (minCPS + maxCPS) / 2;
        int baseDelay = 20 / averageCPS; // ticks per click
        int variance = random.nextInt(3) - 1; // -1, 0, or 1
        clickDelay = Math.max(1, baseDelay + variance);
    }
}