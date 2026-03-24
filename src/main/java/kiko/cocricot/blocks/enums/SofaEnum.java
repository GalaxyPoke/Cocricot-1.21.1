/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.StringIdentifiable
 */
package kiko.cocricot.blocks.enums;

import net.minecraft.util.StringIdentifiable;

public enum SofaEnum implements StringIdentifiable
{
    NONE("none"),
    SLIPPER("slipper"),
    SINGLE_A("single_a"),
    LEFT_A("left_a"),
    BOTH_A("both_a"),
    RIGHT_A("right_a"),
    SINGLE_B("single_b"),
    LEFT_B("left_b"),
    BOTH_B("both_b"),
    RIGHT_B("right_b");

    private final String name;

    private SofaEnum(String name) {
        this.name = name;
    }

    public String asString() {
        return this.name;
    }
}

