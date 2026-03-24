/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.StringIdentifiable
 */
package kiko.cocricot.blocks.enums;

import net.minecraft.util.StringIdentifiable;

public enum FirePlaceEnum implements StringIdentifiable
{
    CENTER("center"),
    LEFT("left"),
    LEFTUP("leftup"),
    UP("up"),
    RIGHTUP("rightup"),
    RIGHT("right");

    private final String name;

    private FirePlaceEnum(String name) {
        this.name = name;
    }

    public String asString() {
        return this.name;
    }
}

