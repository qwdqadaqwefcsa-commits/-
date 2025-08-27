package ru.creepypasta.longleg.util;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageType;
import ru.creepypasta.longleg.LongLegMod;

public class ModDamageSources {
    public static final ResourceKey<DamageType> LONG_LEG_MAGIC = ResourceKey.create(Registries.DAMAGE_TYPE,
            new ResourceLocation(LongLegMod.MODID, "long_leg_magic"));

    public static void bootstrap(BootstrapContext<DamageType> context) {
        context.register(LONG_LEG_MAGIC, new DamageType("longleg.magic", 0.1f));
    }
}
