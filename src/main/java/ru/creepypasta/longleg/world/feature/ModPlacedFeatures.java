package ru.creepypasta.longleg.world.feature;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.levelgen.placement.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import ru.creepypasta.longleg.LongLegMod;

import java.util.List;

public class ModPlacedFeatures {
    public static final DeferredRegister<PlacedFeature> PLACED_FEATURES =
            DeferredRegister.create(Registries.PLACED_FEATURE, LongLegMod.MODID);

    public static final RegistryObject<PlacedFeature> LEAFLESS_TREE_PLACED = PLACED_FEATURES.register("leafless_tree_placed",
            () -> new PlacedFeature(ModConfiguredFeatures.LEAFLESS_TREE.getHolder().get(),
                    List.of(
                            RarityFilter.onAverageOnceEvery(100), // Once every 100 chunks on average
                            InSquarePlacement.spread(),
                            PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                            BiomeFilter.biome()
                    )));


    public static void register(IEventBus eventBus) {
        PLACED_FEATURES.register(eventBus);
    }
}
