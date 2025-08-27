package ru.creepypasta.longleg.world.feature;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import ru.creepypasta.longleg.LongLegMod;

public class ModConfiguredFeatures {
    public static final DeferredRegister<ConfiguredFeature<?, ?>> CONFIGURED_FEATURES =
            DeferredRegister.create(Registries.CONFIGURED_FEATURE, LongLegMod.MODID);

    public static final RegistryObject<ConfiguredFeature<?, ?>> LEAFLESS_TREE =
            CONFIGURED_FEATURES.register("leafless_tree",
                    () -> new ConfiguredFeature<>(ModFeatures.LEAFLESS_TREE.get(), new NoneFeatureConfiguration()));


    public static void register(IEventBus eventBus) {
        CONFIGURED_FEATURES.register(eventBus);
    }
}
