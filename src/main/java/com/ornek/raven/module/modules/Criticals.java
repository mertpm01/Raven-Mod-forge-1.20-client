package com.ornek.raven.module.modules;

import com.ornek.raven.module.Category;
import com.ornek.raven.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;
import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class Criticals extends Module {

    public Criticals() {
        super("Criticals", 0, Category.COMBAT);
    }

    @Override
    public void onEnable() {
        System.out.println("[Criticals] Enabled - Every hit is critical!");
    }

    @Override
    public void onDisable() {
        System.out.println("[Criticals] Disabled");
    }

    @Override
    public void onUpdate() {
    }

    @SubscribeEvent
    public void onAttackEntity(AttackEntityEvent event) {
        if (!isEnabled()) return;

        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null || mc.getConnection() == null) return;

        // Only apply to living entities
        if (!(event.getTarget() instanceof LivingEntity)) return;

        // Player must be on ground and not in water/lava
        if (mc.player.onGround() && !mc.player.isInWater() && !mc.player.isInLava()) {
            // Send fake position packets to simulate jump for critical hit
            double x = mc.player.getX();
            double y = mc.player.getY();
            double z = mc.player.getZ();

            mc.getConnection().send(new ServerboundMovePlayerPacket.Pos(x, y + 0.0625, z, true));
            mc.getConnection().send(new ServerboundMovePlayerPacket.Pos(x, y, z, false));
            mc.getConnection().send(new ServerboundMovePlayerPacket.Pos(x, y + 0.0125, z, false));
            mc.getConnection().send(new ServerboundMovePlayerPacket.Pos(x, y, z, false));
        }
    }
}