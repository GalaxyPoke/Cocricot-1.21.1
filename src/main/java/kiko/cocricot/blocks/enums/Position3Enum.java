/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.StringIdentifiable
 */
package kiko.cocricot.blocks.enums;

import net.minecraft.util.StringIdentifiable;

public enum Position3Enum implements StringIdentifiable
{
    LEFT("left"),
    SINGLE("single"),
    RIGHT("right");

    private final String name;

    private Position3Enum(String name) {
        this.name = name;
    }

    public String asString() {
        return this.name;
    }
}

