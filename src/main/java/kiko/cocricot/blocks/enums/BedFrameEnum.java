/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.StringIdentifiable
 */
package kiko.cocricot.blocks.enums;

import net.minecraft.util.StringIdentifiable;

public enum BedFrameEnum implements StringIdentifiable
{
    CENTER("center"),
    FRONT("front"),
    BACK("back"),
    FRONTR("frontr"),
    BACKR("backr");

    private final String name;

    private BedFrameEnum(String name) {
        this.name = name;
    }

    public String asString() {
        return this.name;
    }
}

