package com.ornek.raven.module.modules.bypass;

import com.ornek.raven.module.Category;
import com.ornek.raven.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ServerboundMovePlayerPacket;

import java.util.ArrayList;
import java.util.List;

public class Blink extends Module {

    private final List<Packet<?>> packetQueue = new ArrayList<>();

    public Blink() {
        super("Blink", 0, Category.BYPASS);
    }

    @Override
    public void onEnable() {
        System.out.println("[Blink] Enabled");
        packetQueue.clear();
    }

    @Override
    public void onDisable() {
        System.out.println("[Blink] Releasing " + packetQueue.size() + " packets");
        releasePackets();
    }

    @Override
    public void onUpdate() {
    }

    public void storePacket(Packet<?> packet) {
        if (isEnabled() && packet instanceof ServerboundMovePlayerPacket) {
            packetQueue.add(packet);
        }
    }

    private void releasePackets() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.getConnection() == null) return;

        for (Packet<?> packet : packetQueue) {
            mc.getConnection().send(packet);
        }
        packetQueue.clear();
    }
}