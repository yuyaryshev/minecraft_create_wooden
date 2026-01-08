package com.yymod.createwooden.content.blocks;

import com.simibubi.create.content.kinetics.simpleRelays.ShaftBlock;
import com.yymod.createwooden.registries.CWBlockEntityTypes;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class WoodenShaftBlock extends ShaftBlock {

    public WoodenShaftBlock(BlockBehaviour.Properties properties) {
        super(properties);
    }

    @Override
    public BlockEntityType<? extends KineticBlockEntity> getBlockEntityType() {
        return CWBlockEntityTypes.WOODEN_KINETIC.get();
    }
}
