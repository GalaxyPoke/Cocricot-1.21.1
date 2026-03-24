/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.fabricmc.fabric.api.item.v1.FabricItemSettings
 *  net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings
 *  net.minecraft.BlockItem
 *  net.minecraft.item.Item.Settings
 *  net.minecraft.Blocks
 *  net.minecraft.Block
 *  net.minecraft.Registry
 *  net.minecraft.Identifier
 *  net.minecraft.MapColor
 *  net.minecraft.AbstractBlock
 *  net.minecraft.block.AbstractBlock.Settings
 *  net.minecraft.Registries
 */
package kiko.cocricot.common;

import kiko.cocricot.Cocricot;
import kiko.cocricot.blocks.Block_10f;
import kiko.cocricot.blocks.Block_OnHalf_ShapeSlim;
import kiko.cocricot.blocks.Block_OnHalf_ShapeSmall;
import kiko.cocricot.blocks.Block_ReplaceDouble_OnHalf;
import kiko.cocricot.blocks.Block_ShapeHalfBottom;
import kiko.cocricot.blocks.Block_ShapeSlim;
import kiko.cocricot.blocks.Block_ShapeSmall;
import kiko.cocricot.blocks.ConnectNSEWBlock;
import kiko.cocricot.blocks.Custom_Bathtub;
import kiko.cocricot.blocks.FacingBlock_ReplaceDouble;
import kiko.cocricot.blocks.FacingBlock_ShapeHalfBottom;
import kiko.cocricot.blocks.FacingBlock_ShapeVSlab;
import kiko.cocricot.blocks.HorizontalFacingBlock;
import kiko.cocricot.blocks.HorizontalFacingBlock_10f;
import kiko.cocricot.blocks.HorizontalFacingBlock_ActionOn;
import kiko.cocricot.blocks.HorizontalFacingBlock_ConnectUDLR;
import kiko.cocricot.blocks.HorizontalFacingBlock_ConnectVertical;
import kiko.cocricot.blocks.HorizontalFacingBlock_ConnectVertical_10f;
import kiko.cocricot.blocks.HorizontalFacingBlock_ConnectVertical_OnHalf_ShapeVSlab;
import kiko.cocricot.blocks.HorizontalFacingBlock_ConnectVertical_ShapeVSlab;
import kiko.cocricot.blocks.HorizontalFacingBlock_OnHalf_ShapeSlim;
import kiko.cocricot.blocks.HorizontalFacingBlock_OnHalf_ShapeVSlab;
import kiko.cocricot.blocks.HorizontalFacingBlock_ReplaceDouble;
import kiko.cocricot.blocks.HorizontalFacingBlock_ShapeCarpet;
import kiko.cocricot.blocks.HorizontalFacingBlock_ShapeHalfBottom;
import kiko.cocricot.blocks.HorizontalFacingBlock_ShapeHalfTop;
import kiko.cocricot.blocks.HorizontalFacingBlock_ShapeSlim;
import kiko.cocricot.blocks.HorizontalFacingBlock_ShapeSmall;
import kiko.cocricot.blocks.HorizontalFacingBlock_ShapeVSlabHalf;
import kiko.cocricot.blocks.SetDoubleBlock;
import kiko.cocricot.blocks.SetDoubleBlock_HorizontalFacing_ShapeVSlab;
// FabricItemSettings removed - using Item.Settings
// FabricBlockSettings removed - using AbstractBlock.Settings
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.block.Blocks;
import net.minecraft.block.Block;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.block.MapColor;
import net.minecraft.block.AbstractBlock;
import net.minecraft.registry.Registries;

public class ModBlocksKitchenFood {
    public static final Block REFRIGERATOR_SILVER = ModBlocksKitchenFood.registerBlock("refrigerator_silver", new HorizontalFacingBlock_ConnectUDLR(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.IRON_GRAY).strength(0.3f)));
    public static final Block REFRIGERATOR_RETRO_WHITE = ModBlocksKitchenFood.registerBlock("refrigerator_retro_white", new HorizontalFacingBlock_ConnectVertical(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.WHITE).strength(0.3f)));
    public static final Block REFRIGERATOR_RETRO_PINK = ModBlocksKitchenFood.registerBlock("refrigerator_retro_pink", new HorizontalFacingBlock_ConnectVertical(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.PINK).strength(0.3f)));
    public static final Block REFRIGERATOR_RETRO_RED = ModBlocksKitchenFood.registerBlock("refrigerator_retro_red", new HorizontalFacingBlock_ConnectVertical(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.DARK_RED).strength(0.3f)));
    public static final Block REFRIGERATOR_RETRO_YELLOW = ModBlocksKitchenFood.registerBlock("refrigerator_retro_yellow", new HorizontalFacingBlock_ConnectVertical(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.YELLOW).strength(0.3f)));
    public static final Block REFRIGERATOR_RETRO_GREEN = ModBlocksKitchenFood.registerBlock("refrigerator_retro_green", new HorizontalFacingBlock_ConnectVertical(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.TERRACOTTA_ORANGE).strength(0.3f)));
    public static final Block REFRIGERATOR_RETRO_BLACK = ModBlocksKitchenFood.registerBlock("refrigerator_retro_black", new HorizontalFacingBlock_ConnectVertical(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.BLACK).strength(0.3f)));
    public static final Block RANGEHOOD_SILVER = ModBlocksKitchenFood.registerBlock("rangehood_silver", new HorizontalFacingBlock_ConnectVertical_10f(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.IRON_GRAY).strength(0.3f).nonOpaque()));
    public static final Block RANGEHOOD_BIG_SILVER = ModBlocksKitchenFood.registerBlock("rangehood_big_silver", new ConnectNSEWBlock(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.IRON_GRAY).strength(0.3f).nonOpaque()));
    public static final Block STOVE_PLATE = ModBlocksKitchenFood.registerBlock("stove_plate", new HorizontalFacingBlock_ShapeCarpet(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.IRON_GRAY).strength(0.3f).nonOpaque()));
    public static final Block STOVE_SILVER = ModBlocksKitchenFood.registerBlock("stove_silver", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.IRON_GRAY).strength(0.3f)));
    public static final Block STOVE_RETRO_WHITE = ModBlocksKitchenFood.registerBlock("stove_retro_white", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.WHITE).strength(0.3f)));
    public static final Block STOVE_RETRO_PINK = ModBlocksKitchenFood.registerBlock("stove_retro_pink", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.PINK).strength(0.3f)));
    public static final Block STOVE_RETRO_RED = ModBlocksKitchenFood.registerBlock("stove_retro_red", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.DARK_RED).strength(0.3f)));
    public static final Block STOVE_RETRO_YELLOW = ModBlocksKitchenFood.registerBlock("stove_retro_yellow", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.YELLOW).strength(0.3f)));
    public static final Block STOVE_RETRO_GREEN = ModBlocksKitchenFood.registerBlock("stove_retro_green", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.TERRACOTTA_ORANGE).strength(0.3f)));
    public static final Block STOVE_RETRO_BLACK = ModBlocksKitchenFood.registerBlock("stove_retro_black", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.BLACK).strength(0.3f)));
    public static final Block SINK_COUNTRY_WHITE = ModBlocksKitchenFood.registerBlock("sink_country_white", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.WHITE).strength(0.3f)));
    public static final Block SINK_COUNTRY_BROWN = ModBlocksKitchenFood.registerBlock("sink_country_brown", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.WHITE).strength(0.3f)));
    public static final Block SINK_SHABBY_WHITE = ModBlocksKitchenFood.registerBlock("sink_shabby_white", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.WHITE).strength(0.3f)));
    public static final Block SINK_SHABBY_WOOD = ModBlocksKitchenFood.registerBlock("sink_shabby_wood", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.TERRACOTTA_BROWN).strength(0.3f)));
    public static final Block SINK_SHABBY_GREEN = ModBlocksKitchenFood.registerBlock("sink_shabby_green", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.TERRACOTTA_ORANGE).strength(0.3f)));
    public static final Block SINK_COLOR_WHITE = ModBlocksKitchenFood.registerBlock("sink_color_white", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.WHITE).strength(0.3f)));
    public static final Block SINK_COLOR_PURPLE = ModBlocksKitchenFood.registerBlock("sink_color_purple", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.CYAN).strength(0.3f)));
    public static final Block SINK_COLOR_PINK = ModBlocksKitchenFood.registerBlock("sink_color_pink", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.PINK).strength(0.3f)));
    public static final Block SINK_COLOR_RED = ModBlocksKitchenFood.registerBlock("sink_color_red", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.DARK_RED).strength(0.3f)));
    public static final Block SINK_COLOR_BROWN = ModBlocksKitchenFood.registerBlock("sink_color_brown", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f)));
    public static final Block SINK_COLOR_ORANGE = ModBlocksKitchenFood.registerBlock("sink_color_orange", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.TERRACOTTA_GRAY).strength(0.3f)));
    public static final Block SINK_COLOR_YELLOW = ModBlocksKitchenFood.registerBlock("sink_color_yellow", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.YELLOW).strength(0.3f)));
    public static final Block SINK_COLOR_LIGHTGREEN = ModBlocksKitchenFood.registerBlock("sink_color_lightgreen", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.TERRACOTTA_ORANGE).strength(0.3f)));
    public static final Block SINK_COLOR_GREEN = ModBlocksKitchenFood.registerBlock("sink_color_green", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.OAK_TAN).strength(0.3f)));
    public static final Block SINK_COLOR_BLUE = ModBlocksKitchenFood.registerBlock("sink_color_blue", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.LIGHT_BLUE).strength(0.3f)));
    public static final Block SINK_COLOR_LIGHTBLUE = ModBlocksKitchenFood.registerBlock("sink_color_lightblue", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.LIGHT_BLUE).strength(0.3f)));
    public static final Block SINK_COLOR_GRAY = ModBlocksKitchenFood.registerBlock("sink_color_gray", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.IRON_GRAY).strength(0.3f)));
    public static final Block SINK_COLOR_BLACK = ModBlocksKitchenFood.registerBlock("sink_color_black", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BLACK).strength(0.3f)));
    public static final Block SINK_PLATE_NONE = ModBlocksKitchenFood.registerBlock("sink_plate_none", new HorizontalFacingBlock_ShapeHalfTop(AbstractBlock.Settings.copy(Blocks.NETHER_BRICKS).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block SINK_PLATE_WHITE = ModBlocksKitchenFood.registerBlock("sink_plate_white", new HorizontalFacingBlock_ActionOn(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block SINK_PLATE_BLEACHED = ModBlocksKitchenFood.registerBlock("sink_plate_bleached", new HorizontalFacingBlock_ActionOn(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block SINK_PLATE_BROWN = ModBlocksKitchenFood.registerBlock("sink_plate_brown", new HorizontalFacingBlock_ActionOn(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block SINK_PLATE_DARK = ModBlocksKitchenFood.registerBlock("sink_plate_dark", new HorizontalFacingBlock_ActionOn(AbstractBlock.Settings.copy(Blocks.SMOOTH_STONE_SLAB).strength(0.3f).nonOpaque()));
    public static final Block SINK_PEDESTAL = ModBlocksKitchenFood.registerBlock("sink_pedestal", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.NETHER_BRICKS).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block SINK_STAINLESS = ModBlocksKitchenFood.registerBlock("sink_stainless", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.IRON_GRAY).strength(0.3f).nonOpaque()));
    public static final Block FAUCET_WALL_SILVER = ModBlocksKitchenFood.registerBlock("faucet_wall_silver", new HorizontalFacingBlock_ShapeVSlabHalf(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.IRON_GRAY).strength(0.3f).nonOpaque()));
    public static final Block FAUCET_BRIDGE_SILVER = ModBlocksKitchenFood.registerBlock("faucet_bridge_silver", new HorizontalFacingBlock_ShapeVSlabHalf(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.IRON_GRAY).strength(0.3f).nonOpaque()));
    public static final Block FAUCET_WALL_GOLD = ModBlocksKitchenFood.registerBlock("faucet_wall_gold", new HorizontalFacingBlock_ShapeVSlabHalf(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.GOLD).strength(0.3f).nonOpaque()));
    public static final Block FAUCET_BRIDGE_GOLD = ModBlocksKitchenFood.registerBlock("faucet_bridge_gold", new HorizontalFacingBlock_ShapeVSlabHalf(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.GOLD).strength(0.3f).nonOpaque()));
    public static final Block FAUCET_WALL_ANTIQUE = ModBlocksKitchenFood.registerBlock("faucet_wall_antique", new HorizontalFacingBlock_ShapeVSlabHalf(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block FAUCET_BRIDGE_ANTIQUE = ModBlocksKitchenFood.registerBlock("faucet_bridge_antique", new HorizontalFacingBlock_ShapeVSlabHalf(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block FAUCET_WALL_BLACK = ModBlocksKitchenFood.registerBlock("faucet_wall_black", new HorizontalFacingBlock_ShapeVSlabHalf(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.BLACK).strength(0.3f).nonOpaque()));
    public static final Block FAUCET_BRIDGE_BLACK = ModBlocksKitchenFood.registerBlock("faucet_bridge_black", new HorizontalFacingBlock_ShapeVSlabHalf(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.BLACK).strength(0.3f).nonOpaque()));
    public static final Block SHOWER_OVERHEAD_SILVER = ModBlocksKitchenFood.registerBlock("shower_overhead_silver", new FacingBlock_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.IRON_GRAY).strength(0.3f).nonOpaque()));
    public static final Block SHOWER_OVERHEAD_GOLD = ModBlocksKitchenFood.registerBlock("shower_overhead_gold", new FacingBlock_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.GOLD).strength(0.3f).nonOpaque()));
    public static final Block SHOWER_OVERHEAD_BLACK = ModBlocksKitchenFood.registerBlock("shower_overhead_black", new FacingBlock_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.BLACK).strength(0.3f).nonOpaque()));
    public static final Block BATHTUB_CLAWFOOT_WHITE = ModBlocksKitchenFood.registerBlock("bathtub_clawfoot_white", new Custom_Bathtub(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block BATHTUB_CLAWFOOT_BLACK = ModBlocksKitchenFood.registerBlock("bathtub_clawfoot_black", new Custom_Bathtub(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block TOILET_TANK = ModBlocksKitchenFood.registerBlock("toilet_tank", new HorizontalFacingBlock_ConnectVertical_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.DARK_OAK_LOG).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block TOILET_TANK_HIGH = ModBlocksKitchenFood.registerBlock("toilet_tank_high", new HorizontalFacingBlock_ConnectVertical_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.DARK_OAK_LOG).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block TOILET_WHITE = ModBlocksKitchenFood.registerBlock("toilet_white", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.DARK_OAK_LOG).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block TOILET_BROWN = ModBlocksKitchenFood.registerBlock("toilet_brown", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.DARK_OAK_LOG).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block TOILET_TANKLESS = ModBlocksKitchenFood.registerBlock("toilet_tankless", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.DARK_OAK_LOG).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block TOILET_PAPERHOLDER_WHITE = ModBlocksKitchenFood.registerBlock("toilet_paperholder_white", new HorizontalFacingBlock_ConnectVertical_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque().noCollision()));
    public static final Block TOILET_PAPERHOLDER_GOLD = ModBlocksKitchenFood.registerBlock("toilet_paperholder_gold", new HorizontalFacingBlock_ConnectVertical_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.GOLD).strength(0.3f).nonOpaque().noCollision()));
    public static final Block TOILET_PAPERHOLDER_BLACK = ModBlocksKitchenFood.registerBlock("toilet_paperholder_black", new HorizontalFacingBlock_ConnectVertical_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.BLACK).strength(0.3f).nonOpaque().noCollision()));
    public static final Block MIRROR_BLOCK = ModBlocksKitchenFood.registerBlock("mirror_block", new Block(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.WHITE).strength(0.3f)));
    public static final Block MIRROR_PLATE = ModBlocksKitchenFood.registerBlock("mirror_plate", new HorizontalFacingBlock_ConnectVertical_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block MIRROR_PLATE_GOLD = ModBlocksKitchenFood.registerBlock("mirror_plate_gold", new HorizontalFacingBlock_ConnectVertical_OnHalf_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block MIRROR_ROUND = ModBlocksKitchenFood.registerBlock("mirror_round", new HorizontalFacingBlock_ConnectVertical_OnHalf_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block MIRROR_ROUND_GOLD = ModBlocksKitchenFood.registerBlock("mirror_round_gold", new HorizontalFacingBlock_ConnectVertical_OnHalf_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block MIRROR_RATTAN = ModBlocksKitchenFood.registerBlock("mirror_rattan", new HorizontalFacingBlock_OnHalf_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block MIRROR_FULLLENGTH_WHITE = ModBlocksKitchenFood.registerBlock("mirror_fulllength_white", new SetDoubleBlock_HorizontalFacing_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block MIRROR_FULLLENGTH_BROWN = ModBlocksKitchenFood.registerBlock("mirror_fulllength_brown", new SetDoubleBlock_HorizontalFacing_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block MIRROR_FULLLENGTH_BLACK = ModBlocksKitchenFood.registerBlock("mirror_fulllength_black", new SetDoubleBlock_HorizontalFacing_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.BLACK).strength(0.3f).nonOpaque()));
    public static final Block STEAM_FOOD = ModBlocksKitchenFood.registerBlock("steam_food", new Block_ShapeSlim(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block DRINK_COFFEE_CUP = ModBlocksKitchenFood.registerBlock("drink_coffee_cup", new Block_ReplaceDouble_OnHalf(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_TILES).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_COFFEE_CUP_BLUE = ModBlocksKitchenFood.registerBlock("drink_coffee_cup_blue", new Block_OnHalf_ShapeSlim(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_TILES).mapColor(MapColor.DIRT_BROWN).strength(0.3f).nonOpaque()));
    public static final Block DRINK_COFFEE_CUP_BREAD = ModBlocksKitchenFood.registerBlock("drink_coffee_cup_bread", new HorizontalFacingBlock_OnHalf_ShapeSlim(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_TILES).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_GREENTEA = ModBlocksKitchenFood.registerBlock("drink_greentea", new Block_ReplaceDouble_OnHalf(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_TILES).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_GREENTEA_DANGO = ModBlocksKitchenFood.registerBlock("drink_greentea_dango", new HorizontalFacingBlock_OnHalf_ShapeSlim(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_TILES).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_MUG_WHITE = ModBlocksKitchenFood.registerBlock("drink_mug_white", new Block_OnHalf_ShapeSmall(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_TILES).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_MUG_FOREST = ModBlocksKitchenFood.registerBlock("drink_mug_forest", new Block_OnHalf_ShapeSmall(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_TILES).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_MUG_BLACK = ModBlocksKitchenFood.registerBlock("drink_mug_black", new Block_OnHalf_ShapeSmall(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_TILES).mapColor(MapColor.BLACK).strength(0.3f).nonOpaque()));
    public static final Block DRINK_GLASS_LATTE = ModBlocksKitchenFood.registerBlock("drink_glass_latte", new Block_OnHalf_ShapeSlim(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block DRINK_GLASS_MINTCHOCOLATE = ModBlocksKitchenFood.registerBlock("drink_glass_mintchocolate", new Block_OnHalf_ShapeSlim(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_TILES).mapColor(MapColor.DIRT_BROWN).strength(0.3f).nonOpaque()));
    public static final Block DRINK_MILKSHAKE_PINK = ModBlocksKitchenFood.registerBlock("drink_milkshake_pink", new Block_OnHalf_ShapeSlim(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_TILES).mapColor(MapColor.TERRACOTTA_ORANGE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_FLOAT_GREEN = ModBlocksKitchenFood.registerBlock("drink_float_green", new Block_OnHalf_ShapeSlim(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_TILES).mapColor(MapColor.TERRACOTTA_ORANGE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_JAR_PINK = ModBlocksKitchenFood.registerBlock("drink_jar_pink", new Block_OnHalf_ShapeSlim(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_TILES).mapColor(MapColor.PINK).strength(0.3f).nonOpaque()));
    public static final Block DRINK_JAR_YELLOW = ModBlocksKitchenFood.registerBlock("drink_jar_yellow", new Block_OnHalf_ShapeSlim(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_TILES).mapColor(MapColor.YELLOW).strength(0.3f).nonOpaque()));
    public static final Block DRINK_JAR_BLUE = ModBlocksKitchenFood.registerBlock("drink_jar_blue", new Block_OnHalf_ShapeSlim(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_TILES).mapColor(MapColor.LIGHT_BLUE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_TAPIOCA_LATTE = ModBlocksKitchenFood.registerBlock("drink_tapioca_latte", new Block_OnHalf_ShapeSlim(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block DRINK_TAPIOCA_STRAWBERRY = ModBlocksKitchenFood.registerBlock("drink_tapioca_strawberry", new Block_OnHalf_ShapeSlim(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.PINK).strength(0.3f).nonOpaque()));
    public static final Block DRINK_TAPIOCA_MATCHA = ModBlocksKitchenFood.registerBlock("drink_tapioca_matcha", new Block_OnHalf_ShapeSlim(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.TERRACOTTA_ORANGE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_CHAMPAGNE = ModBlocksKitchenFood.registerBlock("drink_champagne", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_CHAMPAGNE_ROSE = ModBlocksKitchenFood.registerBlock("drink_champagne_rose", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_WINE_WHITE = ModBlocksKitchenFood.registerBlock("drink_wine_white", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_WINE_RED = ModBlocksKitchenFood.registerBlock("drink_wine_red", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_BEER_MUG_BARREL = ModBlocksKitchenFood.registerBlock("drink_beer_mug_barrel", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_BEER_MUG = ModBlocksKitchenFood.registerBlock("drink_beer_mug", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_BEER_GLASS = ModBlocksKitchenFood.registerBlock("drink_beer_glass", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_WHISKY_GLASS = ModBlocksKitchenFood.registerBlock("drink_whisky_glass", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_COCKTAIL_PINK = ModBlocksKitchenFood.registerBlock("drink_cocktail_pink", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_COCKTAIL_BLUE = ModBlocksKitchenFood.registerBlock("drink_cocktail_blue", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_COCKTAIL_GREEN = ModBlocksKitchenFood.registerBlock("drink_cocktail_green", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_COCONUT = ModBlocksKitchenFood.registerBlock("drink_coconut", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.DARK_RED).strength(0.3f).nonOpaque()));
    public static final Block DRINK_CHAMPAGNE_TOWER = ModBlocksKitchenFood.registerBlock("drink_champagne_tower", new Block(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).strength(0.3f).nonOpaque()));
    public static final Block SHELF_NORMAL_BROWN_WINE = ModBlocksKitchenFood.registerBlock("shelf_normal_brown_wine", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block DRINK_BOTTOLE_WINE = ModBlocksKitchenFood.registerBlock("drink_bottle_wine", new HorizontalFacingBlock_ReplaceDouble(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.BLACK).strength(0.3f).nonOpaque()));
    public static final Block DRINK_BOTTOLE_WINE_LINE = ModBlocksKitchenFood.registerBlock("drink_bottle_wine_line", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.BLACK).strength(0.3f).nonOpaque()));
    public static final Block DRINK_BOTTOLE_COLA = ModBlocksKitchenFood.registerBlock("drink_bottle_cola", new HorizontalFacingBlock_ReplaceDouble(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.DARK_RED).strength(0.3f).nonOpaque()));
    public static final Block FOOD_DISH_SET_NATURAL = ModBlocksKitchenFood.registerBlock("food_dish_set_natural", new HorizontalFacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.NETHER_BRICKS).strength(0.3f).nonOpaque()));
    public static final Block FOOD_DISH_SET_RED = ModBlocksKitchenFood.registerBlock("food_dish_set_red", new HorizontalFacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.NETHER_BRICKS).strength(0.3f).nonOpaque()));
    public static final Block FOOD_BREAKFAST_TOAST = ModBlocksKitchenFood.registerBlock("food_breakfast_toast", new HorizontalFacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block FOOD_BREAKFAST_TOAST_BLUE = ModBlocksKitchenFood.registerBlock("food_breakfast_toast_blue", new HorizontalFacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block FOOD_BREAKFAST_CROISSANT = ModBlocksKitchenFood.registerBlock("food_breakfast_croissant", new HorizontalFacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block FOOD_BREAKFAST_BROISSANT_BLUE = ModBlocksKitchenFood.registerBlock("food_breakfast_croissant_blue", new HorizontalFacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block FOOD_STEAK = ModBlocksKitchenFood.registerBlock("food_steak", new HorizontalFacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block FOOD_STEAK_LUXURY = ModBlocksKitchenFood.registerBlock("food_steak_luxury", new HorizontalFacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block FOOD_PIZZA_TOMATO = ModBlocksKitchenFood.registerBlock("food_pizza_tomato", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block FOOD_PIZZA_CHEESE = ModBlocksKitchenFood.registerBlock("food_pizza_cheese", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block FOOD_HAMBURGER_PLATE = ModBlocksKitchenFood.registerBlock("food_hamburger_plate", new HorizontalFacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block FOOD_HAMBURGER_AMERICAN = ModBlocksKitchenFood.registerBlock("food_hamburger_american", new HorizontalFacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block FOOD_HAMBURGER_FASTFOOD = ModBlocksKitchenFood.registerBlock("food_hamburger_fastfood", new HorizontalFacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block CONDIMENT_KETCHUP = ModBlocksKitchenFood.registerBlock("condiment_ketchup", new HorizontalFacingBlock_ShapeSmall(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.DARK_RED).strength(0.3f).nonOpaque()));
    public static final Block FOOD_SOFTCREAM = ModBlocksKitchenFood.registerBlock("food_softcream", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block FOOD_PANCAKE_PLANE = ModBlocksKitchenFood.registerBlock("food_pancake_plane", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.YELLOW).strength(0.3f).nonOpaque()));
    public static final Block FOOD_PANCAKE_BERRY = ModBlocksKitchenFood.registerBlock("food_pancake_berry", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.YELLOW).strength(0.3f).nonOpaque()));
    public static final Block FOOD_PANCAKE_CHOCOLATE = ModBlocksKitchenFood.registerBlock("food_pancake_chocolate", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block FOOD_CAKE_WHOLE_NATURAL = ModBlocksKitchenFood.registerBlock("food_cake_whole_natural", new HorizontalFacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.STONE).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block FOOD_CAKE_STAND_TART_RED = ModBlocksKitchenFood.registerBlock("food_cake_stand_tart_red", new Block_10f(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.DARK_RED).strength(0.3f).nonOpaque()));
    public static final Block FOOD_CAKE_STAND_TART_YELLOW = ModBlocksKitchenFood.registerBlock("food_cake_stand_tart_yellow", new Block_10f(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.YELLOW).strength(0.3f).nonOpaque()));
    public static final Block FOOD_CAKE_STAND_CUPCAKE = ModBlocksKitchenFood.registerBlock("food_cake_stand_cupcake", new Block_10f(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.YELLOW).strength(0.3f).nonOpaque()));
    public static final Block FOOD_CAKE_STAND_EMPTY = ModBlocksKitchenFood.registerBlock("food_cake_stand_empty", new Block_10f(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block FOOD_JAR_COOKIE = ModBlocksKitchenFood.registerBlock("food_jar_cookie", new Block_10f(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.YELLOW).strength(0.3f).nonOpaque()));
    public static final Block FOOD_BREAD_WOODTRAY_EMPTY = ModBlocksKitchenFood.registerBlock("food_bread_woodtray_empty", new HorizontalFacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block FOOD_BREAD_WOODTRAY = ModBlocksKitchenFood.registerBlock("food_bread_woodtray", new HorizontalFacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block FOOD_BREAD_WOODTRAY_BIG = ModBlocksKitchenFood.registerBlock("food_bread_woodtray_big", new HorizontalFacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block FOOD_BREAD_BAGUETTE = ModBlocksKitchenFood.registerBlock("food_bread_baguette", new HorizontalFacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block FOOD_BREAD_BASKET = ModBlocksKitchenFood.registerBlock("food_bread_basket", new FacingBlock_ReplaceDouble(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block FOOD_BREAD_SHELF = ModBlocksKitchenFood.registerBlock("food_bread_shelf", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f)));
    public static final Block FOOD_BREAD_SHELF_BAGUETTE = ModBlocksKitchenFood.registerBlock("food_bread_shelf_baguette", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f)));
    public static final Block FOOD_BREAD_SHELF_EMPTY = ModBlocksKitchenFood.registerBlock("food_bread_shelf_empty", new HorizontalFacingBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f)));
    public static final Block TONGSTAND = ModBlocksKitchenFood.registerBlock("tongstand", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block PANRACK = ModBlocksKitchenFood.registerBlock("panrack", new SetDoubleBlock(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.IRON_GRAY).strength(0.3f).nonOpaque()));
    public static final Block PANRACK_EMPTY = ModBlocksKitchenFood.registerBlock("panrack_empty", new SetDoubleBlock(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.IRON_GRAY).strength(0.3f).nonOpaque()));
    public static final Block FOOD_PINEAPPLE = ModBlocksKitchenFood.registerBlock("food_pineapple", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block FOOD_BASKET_APPLE = ModBlocksKitchenFood.registerBlock("food_basket_apple", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block BOX_WOOD_FRUITS_RED = ModBlocksKitchenFood.registerBlock("box_wood_fruits_red", new FacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block BOX_WOOD_FRUITS_RED_BIG = ModBlocksKitchenFood.registerBlock("box_wood_fruits_red_big", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block BOX_WOOD_VEGETABLE_RED = ModBlocksKitchenFood.registerBlock("box_wood_vegetable_red", new FacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block BOX_WOOD_VEGETABLE_RED_BIG = ModBlocksKitchenFood.registerBlock("box_wood_vegetable_red_big", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f)));
    public static final Block BOX_WOOD_VEGETABLE_BROWN = ModBlocksKitchenFood.registerBlock("box_wood_vegetable_brown", new FacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block BOX_WOOD_VEGETABLE_BROWN_BIG = ModBlocksKitchenFood.registerBlock("box_wood_vegetable_brown_big", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f)));
    public static final Block BOX_WOOD_VEGETABLE_GREEN = ModBlocksKitchenFood.registerBlock("box_wood_vegetable_green", new FacingBlock_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block BOX_WOOD_VEGETABLE_GREEN_BIG = ModBlocksKitchenFood.registerBlock("box_wood_vegetable_green_big", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f)));
    public static final Block WALLBAR_BRUSH = ModBlocksKitchenFood.registerBlock("wallbar_brush", new HorizontalFacingBlock_ConnectVertical_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).strength(0.3f).nonOpaque()));
    public static final Block WALLBAR_CUTTINGBOARD = ModBlocksKitchenFood.registerBlock("wallbar_cuttingboard", new HorizontalFacingBlock_ConnectVertical_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).strength(0.3f).nonOpaque()));
    public static final Block WALLBAR_FRYINGPAN = ModBlocksKitchenFood.registerBlock("wallbar_fryingpan", new HorizontalFacingBlock_ConnectVertical_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).strength(0.3f).nonOpaque()));
    public static final Block WALLBAR_LADLE = ModBlocksKitchenFood.registerBlock("wallbar_ladle", new HorizontalFacingBlock_ConnectVertical_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).strength(0.3f).nonOpaque()));
    public static final Block WALLBAR_CUP = ModBlocksKitchenFood.registerBlock("wallbar_cup", new HorizontalFacingBlock_ConnectVertical_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).strength(0.3f).nonOpaque()));
    public static final Block WALLSHELF_DISH_COUNTRY = ModBlocksKitchenFood.registerBlock("wallshelf_dish_country", new HorizontalFacingBlock_ConnectVertical_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block WALLSHELF_MUGCUP = ModBlocksKitchenFood.registerBlock("wallshelf_mugcup", new HorizontalFacingBlock_ConnectVertical_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block WALLSHELF_JAR = ModBlocksKitchenFood.registerBlock("wallshelf_jar", new HorizontalFacingBlock_ConnectVertical_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block WALLSHELF_JAR_LONG = ModBlocksKitchenFood.registerBlock("wallshelf_jar_long", new HorizontalFacingBlock_ConnectVertical_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block WALLSHELF_WINEGLASS = ModBlocksKitchenFood.registerBlock("wallshelf_wineglass", new HorizontalFacingBlock_ConnectVertical_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.IRON_BARS).strength(0.3f).nonOpaque()));
    public static final Block WINEGLASSRACK = ModBlocksKitchenFood.registerBlock("wineglassrack", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).strength(0.3f).nonOpaque()));
    public static final Block DRINK_DISPENSER_BLUE = ModBlocksKitchenFood.registerBlock("drink_dispenser_blue", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.LIGHT_BLUE).strength(0.3f).nonOpaque()));
    public static final Block DRINK_DISPENSER_YELLOW = ModBlocksKitchenFood.registerBlock("drink_dispenser_yellow", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.YELLOW).strength(0.3f).nonOpaque()));
    public static final Block DRINK_DISPENSER_PINK = ModBlocksKitchenFood.registerBlock("drink_dispenser_pink", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.WHITE_CONCRETE).mapColor(MapColor.PINK).strength(0.3f).nonOpaque()));
    public static final Block KETTLE_WHITE = ModBlocksKitchenFood.registerBlock("kettle_white", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block KETTLE_RED = ModBlocksKitchenFood.registerBlock("kettle_red", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block KETTLE_GREEN = ModBlocksKitchenFood.registerBlock("kettle_green", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block KETTLE_RETRO_WHITE = ModBlocksKitchenFood.registerBlock("kettle_retro_white", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block KETTLE_RETRO_PINK = ModBlocksKitchenFood.registerBlock("kettle_retro_pink", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block KETTLE_RETRO_BROWN = ModBlocksKitchenFood.registerBlock("kettle_retro_brown", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block KETTLE_RETRO_GREEN = ModBlocksKitchenFood.registerBlock("kettle_retro_green", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block KETTLE_IRON = ModBlocksKitchenFood.registerBlock("kettle_iron", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block KETTLE_SILVER = ModBlocksKitchenFood.registerBlock("kettle_silver", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block MILKPITCHER = ModBlocksKitchenFood.registerBlock("milkpitcher", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block TEAPOT_BLUE = ModBlocksKitchenFood.registerBlock("teapot_blue", new HorizontalFacingBlock_10f(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block TEASET_JAPANESE = ModBlocksKitchenFood.registerBlock("teaset_japanese", new HorizontalFacingBlock_OnHalf_ShapeSlim(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block POT_ENAMELED_RED = ModBlocksKitchenFood.registerBlock("pot_enameled_red", new Block_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.DARK_RED).strength(0.3f).nonOpaque()));
    public static final Block PILE_DISH = ModBlocksKitchenFood.registerBlock("pile_dish", new Block_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.DARK_OAK_LOG).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block PILE_BOWL = ModBlocksKitchenFood.registerBlock("pile_bowl", new Block_ShapeHalfBottom(AbstractBlock.Settings.copy(Blocks.DARK_OAK_LOG).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block PILE_PAPERCUP = ModBlocksKitchenFood.registerBlock("pile_papercup", new HorizontalFacingBlock_ConnectVertical_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block PILE_PAPERCUP_BROWN = ModBlocksKitchenFood.registerBlock("pile_papercup_brown", new HorizontalFacingBlock_ConnectVertical_ShapeVSlab(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.TERRACOTTA_BROWN).strength(0.3f).nonOpaque()));
    public static final Block PILE_MUG = ModBlocksKitchenFood.registerBlock("pile_mug", new HorizontalFacingBlock_ShapeSmall(AbstractBlock.Settings.copy(Blocks.DARK_OAK_LOG).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block PAPERBAG_WHITE = ModBlocksKitchenFood.registerBlock("paperbag_white", new HorizontalFacingBlock_ShapeSmall(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block PAPERBAG = ModBlocksKitchenFood.registerBlock("paperbag", new HorizontalFacingBlock_ShapeSmall(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BROWN).strength(0.3f).nonOpaque()));
    public static final Block PAPERBAG_BLACK = ModBlocksKitchenFood.registerBlock("paperbag_black", new HorizontalFacingBlock_ShapeSmall(AbstractBlock.Settings.copy(Blocks.IRON_BARS).mapColor(MapColor.BLACK).strength(0.3f).nonOpaque()));
    public static final Block COFFEEMILL = ModBlocksKitchenFood.registerBlock("coffeemill", new Block_ShapeSmall(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.BLACK).strength(0.3f).nonOpaque()));
    public static final Block COFFEEGRINDER_WHITE = ModBlocksKitchenFood.registerBlock("coffeegrinder_white", new HorizontalFacingBlock_ShapeSlim(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block COFFEEGRINDER_LIGHTGREEN = ModBlocksKitchenFood.registerBlock("coffeegrinder_lightgreen", new HorizontalFacingBlock_ShapeSlim(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.TERRACOTTA_ORANGE).strength(0.3f).nonOpaque()));
    public static final Block COFFEEGRINDER_RED = ModBlocksKitchenFood.registerBlock("coffeegrinder_red", new HorizontalFacingBlock_ShapeSlim(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.DARK_RED).strength(0.3f).nonOpaque()));
    public static final Block COFFEEGRINDER_BLACK = ModBlocksKitchenFood.registerBlock("coffeegrinder_black", new HorizontalFacingBlock_ShapeSlim(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.BLACK).strength(0.3f).nonOpaque()));
    public static final Block ESPRESSOMACHINE_WHITE = ModBlocksKitchenFood.registerBlock("espressomachine_white", new HorizontalFacingBlock_ShapeSlim(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.WHITE).strength(0.3f).nonOpaque()));
    public static final Block ESPRESSOMACHINE_LIGHTGREEN = ModBlocksKitchenFood.registerBlock("espressomachine_lightgreen", new HorizontalFacingBlock_ShapeSlim(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.TERRACOTTA_ORANGE).strength(0.3f).nonOpaque()));
    public static final Block ESPRESSOMACHINE_RED = ModBlocksKitchenFood.registerBlock("espressomachine_red", new HorizontalFacingBlock_ShapeSlim(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.DARK_RED).strength(0.3f).nonOpaque()));
    public static final Block ESPRESSOMACHINE_BLACK = ModBlocksKitchenFood.registerBlock("espressomachine_black", new HorizontalFacingBlock_ShapeSlim(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.IRON_GRAY).strength(0.3f).nonOpaque()));
    public static final Block ESPRESSOMACHINE_SILVER = ModBlocksKitchenFood.registerBlock("espressomachine_silver", new HorizontalFacingBlock_ShapeSlim(AbstractBlock.Settings.copy(Blocks.IRON_BLOCK).mapColor(MapColor.BLACK).strength(0.3f).nonOpaque()));

    private static Block registerBlock(String name, Block block) {
        ModBlocksKitchenFood.registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of("cocricot", name), block);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of("cocricot", name), new BlockItem(block, (Item.Settings)new Item.Settings()));
    }

    public static void registerModBlocks() {
        Cocricot.LOGGER.info("Registering ModBlocks forcocricot");
    }
}

