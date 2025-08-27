package ru.creepypasta.longleg.event;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.DeathScreen;
import net.minecraft.client.gui.widget.Button;
import net.minecraft.network.chat.Component;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ru.creepypasta.longleg.LongLegMod;
import ru.creepypasta.longleg.entity.client.LongLegModel;
import ru.creepypasta.longleg.entity.client.LongLegRenderer;
import ru.creepypasta.longleg.entity.client.ModelLayerLocations;
import ru.creepypasta.longleg.util.ModDamageSources;
import ru.creepypasta.longleg.entity.ModEntities;

@Mod.EventBusSubscriber(modid = LongLegMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEvents {

    @SubscribeEvent
    public static void registerRenderers(final EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.LONG_LEG.get(), LongLegRenderer::new);
    }

    @SubscribeEvent
    public static void registerLayerDefinitions(final EntityRenderersEvent.RegisterLayerDefinitions event) {
        event.registerLayerDefinition(ModelLayerLocations.LONG_LEG, LongLegModel::createBodyLayer);
    }

    @Mod.EventBusSubscriber(modid = LongLegMod.MODID, value = Dist.CLIENT)
    public static class ForgeEvents {
        @SubscribeEvent
        public static void onScreenInit(ScreenEvent.Init.Post event) {
            if (event.getScreen() instanceof DeathScreen) {
                DeathScreen deathScreen = (DeathScreen) event.getScreen();
                Minecraft mc = Minecraft.getInstance();
                if (mc.player != null && mc.player.getLastDamageSource() != null) {
                    if (mc.player.getLastDamageSource().type().equals(mc.player.level().registryAccess().registryOrThrow(net.minecraft.core.registries.Registries.DAMAGE_TYPE).get(ModDamageSources.LONG_LEG_MAGIC))) {
                        // Disable original buttons
                        deathScreen.children().stream()
                                .filter(widget -> widget instanceof Button)
                                .forEach(widget -> ((Button) widget).active = false);

                        // Add new Chat button
                        Button chatButton = Button.builder(Component.literal("Чат"), (button) -> {
                            // TODO: Open chat or text input
                        }).bounds(deathScreen.width / 2 - 100, deathScreen.height / 4 + 120, 200, 20).build();
                        event.addListener(chatButton);
                    }
                }
            }
        }
    }
}
