package ru.creepypasta.longleg.entity;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import ru.creepypasta.longleg.LongLegMod;
import ru.creepypasta.longleg.entity.custom.LongLegEntity;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, LongLegMod.MODID);

    public static final RegistryObject<EntityType<LongLegEntity>> LONG_LEG =
            ENTITY_TYPES.register("long_leg",
                    () -> EntityType.Builder.of(LongLegEntity::new, MobCategory.MONSTER)
                            .sized(0.5f, 3.0f) // Example size
                            .build(new ResourceLocation(LongLegMod.MODID, "long_leg").toString()));


    public static void register(IEventBus eventBus) {
        ENTITY_TYPES.register(eventBus);
    }
}
