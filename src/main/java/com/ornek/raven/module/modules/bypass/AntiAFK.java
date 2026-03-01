package com.ornek.raven.module.modules.bypass;

import com.ornek.raven.module.Category;
import com.ornek.raven.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;

public class AntiAFK extends Module {

    private int tickCounter = 0;
    private int randomInterval;

    public AntiAFK() {
        super("AntiAFK", 0, Category.BYPASS);
        randomizeInterval();
    }

    @Override
    public void onEnable() {
        tickCounter = 0;
        randomizeInterval();
        System.out.println("[AntiAFK] Enabled - Interval: " + randomInterval);
    }

    @Override
    public void onDisable() {
        System.out.println("[AntiAFK] Disabled");
    }

    @Override
    public void onUpdate() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.getConnection() == null) return;

        tickCounter++;

        if (tickCounter >= randomInterval) {
            double x = mc.player.getX();
            double y = mc.player.getY();
            double z = mc.player.getZ();
            
            // İnsan benzeri rastgele hareket
            double offset = BypassUtil.humanize(0.01, 0.3);

            mc.getConnection().send(new ServerboundMovePlayerPacket.Pos(x, y + offset, z, mc.player.onGround()));
            mc.getConnection().send(new ServerboundMovePlayerPacket.Pos(x, y, z, mc.player.onGround()));

            tickCounter = 0;
            randomizeInterval();
        }
    }
    
    private void randomizeInterval() {
        // 300-500 tick arası rastgele interval (15-25 saniye)
        randomInterval = 300 + (int)(Math.random() * 200);
    }
}
