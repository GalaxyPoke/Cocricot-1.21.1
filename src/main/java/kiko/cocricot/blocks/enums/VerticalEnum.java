/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.StringIdentifiable
 */
package kiko.cocricot.blocks.enums;

import net.minecraft.util.StringIdentifiable;

public enum VerticalEnum implements StringIdentifiable
{
    SINGLE("single"),
    UPPER("upper"),
    MIDDLE("middle"),
    LOWER("lower");

    private final String name;

    private VerticalEnum(String name) {
        this.name = name;
    }

    public String asString() {
        return this.name;
    }
}

