/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.StringIdentifiable
 */
package kiko.cocricot.blocks.enums;

import net.minecraft.util.StringIdentifiable;

public enum BathtubEnum implements StringIdentifiable
{
    EMPTY("empty"),
    WATER("water"),
    ROSE("rose");

    private final String name;

    private BathtubEnum(String name) {
        this.name = name;
    }

    public String asString() {
        return this.name;
    }
}

