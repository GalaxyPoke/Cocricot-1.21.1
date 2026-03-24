/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.StringIdentifiable
 */
package kiko.cocricot.blocks.enums;

import net.minecraft.util.StringIdentifiable;

public enum ShiftEnum implements StringIdentifiable
{
    NONE("none"),
    NORTH("north"),
    SOUTH("south"),
    EAST("east"),
    WEST("west"),
    UP("up"),
    DOWN("down");

    private final String name;

    private ShiftEnum(String name) {
        this.name = name;
    }

    public String asString() {
        return this.name;
    }
}

