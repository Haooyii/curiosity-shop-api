package com.joyfe.curiosityshop.model;

// EARLY, MID y LATE salen una vez en cada build; CUSTOM son las propias del autor
public enum SectionKind {
    EARLY,
    MID,
    LATE,
    CUSTOM;

    public boolean isMain() {
        return this != CUSTOM;
    }
}
