package com.ornek.raven.module.modules;

import com.ornek.raven.module.Category;
import com.ornek.raven.module.Module;
import net.minecraft.client.Minecraft;
import net.minecraftforge.event.entity.living.LivingAttackEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class GodMode extends Module {

    private final Minecraft mc = Minecraft.getInstance();

    public GodMode() {
        // Module(isim, tuş, kategori) formatı
        super("GodMode", 0, Category.PLAYER);
    }

    @Override
    public void onUpdate() {
        // En verimli gizli yöntem: Canı her tick'te tazele
        if (this.isEnabled() && mc.player != null) {
            mc.player.setHealth(mc.player.getMaxHealth());
            mc.player.getFoodData().setFoodLevel(20);
        }
    }

    @Override
    public void onEnable() {
        // Modül açıldığında konsola bilgi basabilirsin
    }

    @Override
    public void onDisable() {
        // Kapandığında yapılacak bir şey yok
    }

    @SubscribeEvent
    public void onAttack(LivingAttackEvent event) {
        // En gizli yöntem: Hasar sinyalini direkt Forge seviyesinde iptal et.
        // Böylece "Ouch" sesi çıkmaz ve ekran sallanmaz.
        if (this.isEnabled() && mc.player != null && event.getEntity().equals(mc.player)) {
            event.setCanceled(true);
        }
    }
}