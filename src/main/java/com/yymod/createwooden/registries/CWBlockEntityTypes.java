package com.yymod.createwooden.registries;

import com.tterrag.registrate.util.entry.BlockEntityEntry;
import com.yymod.createwooden.content.blocks.WoodenKineticBlockEntity;

import static com.yymod.createwooden.YYCreateWooden.REGISTRATE;

public class CWBlockEntityTypes {

    public static final BlockEntityEntry<WoodenKineticBlockEntity> WOODEN_KINETIC = REGISTRATE
            .blockEntity("wooden_kinetic", WoodenKineticBlockEntity::new)
            .validBlocks(
                    CWBlocks.WOODEN_COGWHEEL,
                    CWBlocks.WOODEN_LARGE_COGWHEEL,
                    CWBlocks.WOODEN_SHAFT)
            .register();

    public static void register() {
    }
}
