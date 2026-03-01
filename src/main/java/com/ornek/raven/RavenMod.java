package com.ornek.raven;

import com.ornek.raven.config.ConfigManager;
import com.ornek.raven.handlers.EventHandler;
import com.ornek.raven.module.ModuleManager;
import com.ornek.raven.module.modules.*;
import com.ornek.raven.module.modules.bypass.*;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;

@Mod("raven")
public class RavenMod {
    
    public static final String MOD_ID = "raven";
    public static final String VERSION = "1.0";

    public RavenMod() {
        long startTime = System.currentTimeMillis();
        
        System.out.println("========================================");
        System.out.println("    RAVEN MOD | FORGE 1.20.1 | CLIENT");
        System.out.println("    Version: " + VERSION);
        System.out.println("    Loading...");
        System.out.println("========================================");

        // Initialize config system
        ConfigManager.init();

        // Register event handler
        MinecraftForge.EVENT_BUS.register(EventHandler.class);

        // Initialize modules
        initCombatModules();
        initVisualModules();
        initMovementModules();
        initPlayerModules();
        initBypassModules();

        // Load config after all modules are registered
        ConfigManager.loadConfig();

        long loadTime = System.currentTimeMillis() - startTime;
        
        System.out.println("========================================");
        System.out.println("    RAVEN MOD - LOADED");
        System.out.println("    Modules: " + ModuleManager.getModules().size());
        System.out.println("    Enabled: " + ModuleManager.getEnabledCount());
        System.out.println("    Load Time: " + loadTime + "ms");
        System.out.println("========================================");
    }

    private void initCombatModules() {
        KillAura killAura = new KillAura();
        SuperKillAura superKillAura = new SuperKillAura();
        AntiKnockback antiKnockback = new AntiKnockback();
        Criticals criticals = new Criticals();
        Reach reach = new Reach();
        AutoClicker autoClicker = new AutoClicker();

        ModuleManager.registerModule(killAura);
        ModuleManager.registerModule(superKillAura);
        ModuleManager.registerModule(antiKnockback);
        ModuleManager.registerModule(criticals);
        ModuleManager.registerModule(reach);
        ModuleManager.registerModule(autoClicker);

        // Register event-based modules
        MinecraftForge.EVENT_BUS.register(superKillAura);
        MinecraftForge.EVENT_BUS.register(antiKnockback);
        MinecraftForge.EVENT_BUS.register(criticals);
    }

    private void initVisualModules() {
        MobESP mobESP = new MobESP();
        
        ModuleManager.registerModule(mobESP);
        MinecraftForge.EVENT_BUS.register(mobESP);
    }

    private void initMovementModules() {
        Speed speed = new Speed();
        Fly fly = new Fly();
        SpiderMan spiderMan = new SpiderMan();
        Sprint sprint = new Sprint();

        ModuleManager.registerModule(speed);
        ModuleManager.registerModule(fly);
        ModuleManager.registerModule(spiderMan);
        ModuleManager.registerModule(sprint);

        // Auto-enable Sprint (if not loaded from config)
        if (!sprint.isEnabled()) {
            sprint.setEnabled(true);
            System.out.println("[AUTO-ENABLE] Sprint");
        }
    }

    private void initPlayerModules() {
        NoFall noFall = new NoFall();
        GodMode godMode = new GodMode();

        ModuleManager.registerModule(noFall);
        ModuleManager.registerModule(godMode);
        
        MinecraftForge.EVENT_BUS.register(godMode);
    }

    private void initBypassModules() {
        AntiAFK antiAFK = new AntiAFK();
        NoSlowdown noSlowdown = new NoSlowdown();
        Blink blink = new Blink();
        Phase phase = new Phase();

        ModuleManager.registerModule(antiAFK);
        ModuleManager.registerModule(noSlowdown);
        ModuleManager.registerModule(blink);
        ModuleManager.registerModule(phase);

        // Auto-enable bypass modules (if not loaded from config)
        if (!noSlowdown.isEnabled()) {
            noSlowdown.setEnabled(true);
            System.out.println("[AUTO-ENABLE] NoSlowdown");
        }
    }
}
