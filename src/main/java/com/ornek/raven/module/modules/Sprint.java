package com.ornek.raven.module.modules;

import com.ornek.raven.module.Category;
import com.ornek.raven.module.Module;
import com.ornek.raven.module.modules.bypass.BypassUtil;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;

public class Sprint extends Module {
    
    private static final Minecraft mc = Minecraft.getInstance();
    private int tickCounter = 0;
    
    public Sprint() {
        super("Sprint", "Otomatik koşma (insan benzeri)", 0, Category.MOVEMENT);
    }
    
    @Override
    public void onEnable() {
        tickCounter = 0;
    }
    
    @Override
    public void onDisable() {
        LocalPlayer player = mc.player;
        if (player != null) {
            player.setSprinting(false);
        }
    }
    
    @Override
    public void onUpdate() {
        LocalPlayer player = mc.player;
        if (player == null) return;
        
        tickCounter++;
        
        // İnsan benzeri davranış için rastgele kontroller
        if (BypassUtil.shouldExecuteRandom(tickCounter, 1, 3)) {
            // Oyuncu hareket ediyorsa ve açlık seviyesi yeterliyse sprint yap
            if (player.input.forwardImpulse > 0 && !player.isSprinting() && 
                player.getFoodData().getFoodLevel() > 6) {
                
                // %95 olasılıkla sprint yap (insan benzeri)
                if (BypassUtil.chance(0.95)) {
                    player.setSprinting(true);
                }
            }
        }
    }
}
