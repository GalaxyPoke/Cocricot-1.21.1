/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.StringIdentifiable
 */
package kiko.cocricot.blocks.enums;

import net.minecraft.util.StringIdentifiable;

public enum PositionEnum implements StringIdentifiable
{
    TOP("top"),
    BOTTOM("bottom");

    private final String name;

    private PositionEnum(String name) {
        this.name = name;
    }

    public String asString() {
        return this.name;
    }
}

