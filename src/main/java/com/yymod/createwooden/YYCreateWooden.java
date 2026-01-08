package com.yymod.createwooden;

import com.mojang.logging.LogUtils;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.api.stress.BlockStressValues;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.yymod.createwooden.config.CWConfigs;
import com.yymod.createwooden.registries.CWBlockEntityTypes;
import com.yymod.createwooden.registries.CWBlocks;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import org.slf4j.Logger;

@Mod(YYCreateWooden.MOD_ID)
public class YYCreateWooden {

    public static final String MOD_ID = "yy_create_wooden";

    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(MOD_ID);
    public static final Logger LOGGER = LogUtils.getLogger();

    public YYCreateWooden() {
        IEventBus eventBus = FMLJavaModLoadingContext.get().getModEventBus();
        REGISTRATE.registerEventListeners(eventBus);

        CWConfigs.register(ModLoadingContext.get());

        CWBlocks.register();
        CWBlockEntityTypes.register();

        eventBus.addListener(YYCreateWooden::commonSetup);

        DistExecutor.unsafeRunWhenOn(Dist.CLIENT, () -> () -> YYCreateWoodenClient.loadClient(eventBus));
    }

    public static ResourceLocation genRL(String path) {
        return new ResourceLocation(MOD_ID, path);
    }

    private static void commonSetup(final FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            BlockStressValues.IMPACTS.register(CWBlocks.WOODEN_COGWHEEL.get(), () -> {
                double waterWheelCapacity = BlockStressValues.getCapacity(AllBlocks.WATER_WHEEL.get());
                double fraction = CWConfigs.common().woodenKinetics.stressImpactWaterWheelFraction.get();
                return waterWheelCapacity * fraction;
            });
            BlockStressValues.IMPACTS.register(CWBlocks.WOODEN_LARGE_COGWHEEL.get(), () -> {
                double waterWheelCapacity = BlockStressValues.getCapacity(AllBlocks.WATER_WHEEL.get());
                double fraction = CWConfigs.common().woodenKinetics.stressImpactWaterWheelFraction.get();
                return waterWheelCapacity * fraction;
            });
        });
    }
}
