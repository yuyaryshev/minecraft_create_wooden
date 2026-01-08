package com.yymod.createwooden.mixin;

import com.simibubi.create.AllBlocks;
import com.simibubi.create.api.stress.BlockStressValues;
import com.simibubi.create.content.kinetics.KineticNetwork;
import com.simibubi.create.content.kinetics.base.KineticBlockEntity;
import com.yymod.createwooden.config.CWConfigs;
import com.yymod.createwooden.registries.CWBlocks;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = KineticBlockEntity.class, remap = false)
public abstract class KineticBlockEntityMixin {

    @Inject(method = "tick", at = @At("TAIL"), remap = false)
    private void yy$woodenBreakCheck(CallbackInfo ci) {
        KineticBlockEntity self = (KineticBlockEntity) (Object) this;
        Level level = self.getLevel();
        if (level == null || level.isClientSide())
            return;

        BlockState state = self.getBlockState();
        if (!CWBlocks.isWoodenKinetic(state))
            return;

        float speed = Math.abs(self.getSpeed());
        if (speed <= 0)
            return;

        double speedChance = perRotationChance(
                speed,
                CWConfigs.common().woodenKinetics.safeSpeedRpm.get(),
                CWConfigs.common().woodenKinetics.maxSpeedRpm.get(),
                CWConfigs.common().woodenKinetics.breakRotationsAtMaxSpeed.get());

        KineticNetwork network = self.getOrCreateNetwork();
        double waterWheelCapacity = BlockStressValues.getCapacity(AllBlocks.WATER_WHEEL.get());
        double stressWaterWheels = waterWheelCapacity > 0 ? network.calculateStress() / waterWheelCapacity : 0.0;
        double stressChance = perRotationChance(
                stressWaterWheels,
                CWConfigs.common().woodenKinetics.safeStressWaterWheels.get(),
                CWConfigs.common().woodenKinetics.maxStressWaterWheels.get(),
                CWConfigs.common().woodenKinetics.breakRotationsAtMaxStress.get());

        double combinedChance = 1.0 - ((1.0 - speedChance) * (1.0 - stressChance));
        if (combinedChance <= 0)
            return;

        double rotationsThisTick = speed / 1200.0;
        double chanceThisTick = combinedChance * rotationsThisTick;
        if (chanceThisTick <= 0)
            return;

        if (level.random.nextDouble() < Math.min(1.0, chanceThisTick))
            level.destroyBlock(self.getBlockPos(), true);
    }

    private static double perRotationChance(double value, int safeThreshold, int maxThreshold, int breakRotationsAtMax) {
        if (breakRotationsAtMax <= 0)
            return 0.0;
        if (value <= safeThreshold)
            return 0.0;
        if (maxThreshold <= safeThreshold)
            return 1.0 / breakRotationsAtMax;

        double clamped = Math.min(value, maxThreshold);
        double ratio = (clamped - safeThreshold) / (maxThreshold - safeThreshold);
        return ratio / breakRotationsAtMax;
    }
}
