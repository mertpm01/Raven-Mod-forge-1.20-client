package com.ornek.raven.module;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class ModuleManager {
    private static final List<Module> modules = new ArrayList<>();
    private static final Map<String, Module> moduleMap = new ConcurrentHashMap<>();
    private static final Map<Category, List<Module>> categoryMap = new EnumMap<>(Category.class);

    public static void registerModule(Module module) {
        if (moduleMap.containsKey(module.getName().toLowerCase())) {
            System.err.println("[ModuleManager] Duplicate module: " + module.getName());
            return;
        }

        modules.add(module);
        moduleMap.put(module.getName().toLowerCase(), module);
        
        categoryMap.computeIfAbsent(module.getCategory(), k -> new ArrayList<>()).add(module);
        
        System.out.println("[ModuleManager] Registered: " + module.getName());
    }

    public static void onKeyPress(int keyCode) {
        if (keyCode <= 0) return;
        
        modules.stream()
            .filter(m -> m.getKeyCode() == keyCode)
            .forEach(Module::toggle);
    }

    public static void onUpdate() {
        modules.stream()
            .filter(Module::isEnabled)
            .forEach(Module::onUpdate);
    }

    public static List<Module> getModules() {
        return Collections.unmodifiableList(modules);
    }

    public static List<Module> getModulesByCategory(Category category) {
        return categoryMap.getOrDefault(category, Collections.emptyList());
    }

    public static Module getModuleByName(String name) {
        return moduleMap.get(name.toLowerCase());
    }

    public static void enableModule(String name) {
        Module module = getModuleByName(name);
        if (module != null && !module.isEnabled()) {
            module.setEnabled(true);
        }
    }

    public static void disableModule(String name) {
        Module module = getModuleByName(name);
        if (module != null && module.isEnabled()) {
            module.setEnabled(false);
        }
    }

    public static void disableAll() {
        modules.stream()
            .filter(Module::isEnabled)
            .forEach(m -> m.setEnabled(false));
    }

    public static int getEnabledCount() {
        return (int) modules.stream().filter(Module::isEnabled).count();
    }
}
