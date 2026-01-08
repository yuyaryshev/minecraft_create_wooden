package com.yymod.createwooden.content.blocks;

import com.simibubi.create.content.kinetics.simpleRelays.CogWheelBlock;
import com.yymod.createwooden.registries.CWBlockEntityTypes;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public class WoodenCogWheelBlock extends CogWheelBlock {

    public WoodenCogWheelBlock(boolean large, BlockBehaviour.Properties properties) {
        super(large, properties);
    }

    @Override
    public BlockEntityType<? extends KineticBlockEntity> getBlockEntityType() {
        return CWBlockEntityTypes.WOODEN_KINETIC.get();
    }
}
