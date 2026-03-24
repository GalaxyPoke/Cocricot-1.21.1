/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.api.ModInitializer
 *  net.minecraft.Item
 *  net.minecraft.Items
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 */
package kiko.cocricot;

import kiko.cocricot.common.ModBlocks;
import kiko.cocricot.common.ModBlocksKitchenFood;
import kiko.cocricot.common.ModItemGroups;
import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.item.Items;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Cocricot
implements ModInitializer {
    public static final String MOD_ID = "cocricot";
    public static final Logger LOGGER = LoggerFactory.getLogger("cocricot");
    public static final Item MOD_TOOL = Items.WOODEN_AXE;

    public void onInitialize() {
        ModItemGroups.registerItemGroups();
        ModBlocks.registerModBlocks();
        ModBlocksKitchenFood.registerModBlocks();
    }
}

