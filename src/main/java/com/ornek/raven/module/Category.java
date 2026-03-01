package com.ornek.raven.module;

public enum Category {
    COMBAT("Combat"),
    VISUAL("Visual"),
    MOVEMENT("Movement"),
    PLAYER("Player"),
    BYPASS("Bypass");  // YENİ EKLE

    private final String name;

    Category(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}