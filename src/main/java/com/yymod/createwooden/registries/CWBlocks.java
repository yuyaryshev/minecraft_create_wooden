package com.yymod.createwooden.registries;

import com.simibubi.create.content.kinetics.simpleRelays.CogWheelBlock;
import com.simibubi.create.content.kinetics.simpleRelays.CogwheelBlockItem;
import com.tterrag.registrate.util.entry.BlockEntry;
import com.tterrag.registrate.util.entry.ItemEntry;
import com.yymod.createwooden.content.blocks.WoodenCogWheelBlock;
import com.yymod.createwooden.content.blocks.WoodenShaftBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

import static com.simibubi.create.foundation.data.TagGen.axeOnly;
import static com.yymod.createwooden.YYCreateWooden.REGISTRATE;

public class CWBlocks {

    public static final BlockEntry<WoodenCogWheelBlock> WOODEN_COGWHEEL = REGISTRATE
            .block("wooden_cogwheel", props -> new WoodenCogWheelBlock(false, props))
            .initialProperties(() -> Blocks.OAK_PLANKS)
            .transform(axeOnly())
            .register();

    public static final BlockEntry<WoodenCogWheelBlock> WOODEN_LARGE_COGWHEEL = REGISTRATE
            .block("wooden_large_cogwheel", props -> new WoodenCogWheelBlock(true, props))
            .initialProperties(() -> Blocks.OAK_PLANKS)
            .transform(axeOnly())
            .register();

    public static final BlockEntry<WoodenShaftBlock> WOODEN_SHAFT = REGISTRATE
            .block("wooden_shaft", WoodenShaftBlock::new)
            .initialProperties(() -> Blocks.OAK_PLANKS)
            .transform(axeOnly())
            .simpleItem()
            .register();

    public static final ItemEntry<CogwheelBlockItem> WOODEN_COGWHEEL_ITEM = REGISTRATE
            .item("wooden_cogwheel", properties -> new CogwheelBlockItem((CogWheelBlock) WOODEN_COGWHEEL.get(), properties))
            .register();

    public static final ItemEntry<CogwheelBlockItem> WOODEN_LARGE_COGWHEEL_ITEM = REGISTRATE
            .item("wooden_large_cogwheel", properties -> new CogwheelBlockItem((CogWheelBlock) WOODEN_LARGE_COGWHEEL.get(), properties))
            .register();

    public static boolean isWoodenKinetic(BlockState state) {
        Block block = state.getBlock();
        return block == WOODEN_COGWHEEL.get()
                || block == WOODEN_LARGE_COGWHEEL.get()
                || block == WOODEN_SHAFT.get();
    }

    public static void register() {
    }
}
