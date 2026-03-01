package com.ornek.raven.module.modules;

import com.ornek.raven.module.Category;
import com.ornek.raven.module.Module;

public class Reach extends Module {

    public double reachDistance = 4.0; // 3.0-6.0 arası (default: 3.0)

    public Reach() {
        super("Reach", 0, Category.COMBAT);
    }

    @Override
    public void onEnable() {
        System.out.println("[Reach] Enabled - Range: " + reachDistance + " blocks");
    }

    @Override
    public void onDisable() {
        System.out.println("[Reach] Disabled");
    }

    @Override
    public void onUpdate() {
        // Reach is handled via mixin or reflection
        // This module just stores the value
    }

    public double getReachDistance() {
        return isEnabled() ? reachDistance : 3.0;
    }
}