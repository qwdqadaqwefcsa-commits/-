package ru.creepypasta.longleg.event;

import net.minecraft.server.level.ServerLevel;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import ru.creepypasta.longleg.LongLegMod;
import ru.creepypasta.longleg.command.ModCommands;
import ru.creepypasta.longleg.trial.TrialManager;
import ru.creepypasta.longleg.world.SummoningSickness;

@Mod.EventBusSubscriber(modid = LongLegMod.MODID)
public class ModEvents {

    @SubscribeEvent
    public static void onCommandsRegister(RegisterCommandsEvent event) {
        ModCommands.register(event.getDispatcher());
    }

    @SubscribeEvent
    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            // Tick summoning sickness
            if (SummoningSickness.isActive()) {
                SummoningSickness.tick();
                for (ServerLevel level : event.getServer().getAllLevels()) {
                    level.setDayTime(level.getDayTime() + 100); // Increase time faster
                }
            }

            // Tick trial manager
            if(TrialManager.isTrialActive()) {
                TrialManager.tick();
            }
        }
    }
}
