/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.Item
 *  net.minecraft.Block
 *  net.minecraft.Identifier
 *  net.minecraft.RegistryKey
 *  net.minecraft.TagKey
 *  net.minecraft.RegistryKeys
 */
package kiko.cocricot.common;

import net.minecraft.item.Item;
import net.minecraft.block.Block;
import net.minecraft.util.Identifier;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.registry.RegistryKeys;

public class ModTags {

    public static class Items {
        private static TagKey<Item> createTag(String name) {
            return TagKey.of(RegistryKeys.ITEM, Identifier.of("cocricot", name));
        }
    }

    public static class Blocks {
        public static final TagKey<Block> SHELF_BOOK_CLASSIC = Blocks.createTag("shelf_book_classic");
        public static final TagKey<Block> SHELF_BOOK_CLASSIC_VSLAB = Blocks.createTag("shelf_book_classic_vslab");

        private static TagKey<Block> createTag(String name) {
            return TagKey.of(RegistryKeys.BLOCK, Identifier.of("cocricot", name));
        }
    }
}

