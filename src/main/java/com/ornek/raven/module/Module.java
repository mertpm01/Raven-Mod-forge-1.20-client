package com.ornek.raven.module;

public abstract class Module {
    private final String name;
    private final String description;
    private final int keyCode;
    private final Category category;
    private boolean enabled;

    public Module(String name, int keyCode, Category category) {
        this(name, "", keyCode, category);
    }

    public Module(String name, String description, int keyCode, Category category) {
        this.name = name;
        this.description = description;
        this.keyCode = keyCode;
        this.category = category;
        this.enabled = false;
    }

    public void toggle() {
        setEnabled(!enabled);
    }

    public void setEnabled(boolean enabled) {
        if (this.enabled == enabled) return;
        
        this.enabled = enabled;
        if (enabled) {
            onEnable();
        } else {
            onDisable();
        }
    }

    public abstract void onEnable();
    public abstract void onDisable();
    public abstract void onUpdate();

    // Getters
    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public int getKeyCode() {
        return keyCode;
    }

    public Category getCategory() {
        return category;
    }

    public boolean isEnabled() {
        return enabled;
    }

    @Override
    public String toString() {
        return name + " [" + category.getName() + "]";
    }
}
