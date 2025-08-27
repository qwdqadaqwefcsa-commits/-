package ru.creepypasta.longleg;

import com.mojang.logging.LogUtils;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;
import ru.creepypasta.longleg.entity.ModEntities;
import ru.creepypasta.longleg.entity.custom.LongLegEntity;
import ru.creepypasta.longleg.sound.ModSounds;
import ru.creepypasta.longleg.world.feature.ModConfiguredFeatures;
import ru.creepypasta.longleg.world.feature.ModFeatures;
import ru.creepypasta.longleg.world.feature.ModPlacedFeatures;

@Mod(LongLegMod.MODID)
public class LongLegMod {
    public static final String MODID = "longleg";
    private static final Logger LOGGER = LogUtils.getLogger();

    public LongLegMod() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        ModEntities.register(modEventBus);
        ModSounds.register(modEventBus);
        ModFeatures.register(modEventBus);
        ModConfiguredFeatures.register(modEventBus);
        ModPlacedFeatures.register(modEventBus);

        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::addEntityAttributes);


        // Register ourselves for server and other game events we are interested in
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("HELLO FROM COMMON SETUP");
    }

    private void addEntityAttributes(EntityAttributeCreationEvent event) {
        event.put(ModEntities.LONG_LEG.get(), LongLegEntity.createAttributes().build());
    }


    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }
}
