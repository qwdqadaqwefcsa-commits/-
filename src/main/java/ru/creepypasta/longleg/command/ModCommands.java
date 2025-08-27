package ru.creepypasta.longleg.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import ru.creepypasta.longleg.entity.ModEntities;
import ru.creepypasta.longleg.entity.custom.LongLegEntity;
import ru.creepypasta.longleg.sound.ModSounds;
import ru.creepypasta.longleg.world.SummoningSickness;
import ru.creepypasta.longleg.world.saveddata.LongLegMemory;

public class ModCommands {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("summonlongleg")
                .requires(source -> source.hasPermission(2))
                .executes(context -> {
                    return summonLongLeg(context.getSource());
                }));

        dispatcher.register(Commands.literal("banishlongleg")
                .requires(source -> source.hasPermission(2))
                .executes(context -> {
                    return banishLongLeg(context.getSource());
                }));
    }

    private static int summonLongLeg(CommandSourceStack source) throws CommandSyntaxException {
        ServerPlayer player = source.getPlayerOrException();
        ServerLevel level = player.serverLevel();
        BlockPos position = player.blockPosition();

        // Summon the entity
        ModEntities.LONG_LEG.get().spawn(level, position, net.minecraft.world.entity.MobSpawnType.COMMAND);

        // Summon lightning
        LightningBolt lightning = new LightningBolt(EntityType.LIGHTNING_BOLT, level);
        lightning.setPos(position.getX(), position.getY(), position.getZ());
        level.addFreshEntity(lightning);

        // Play sound
        level.playSound(null, position, ModSounds.LONGLEG_SUMMON.get(), SoundSource.HOSTILE, 1.0f, 1.0f);

        // Start day/night flashing
        SummoningSickness.start();

        source.sendSuccess(() -> net.minecraft.network.chat.Component.literal("You have summoned it..."), true);

        return 1;
    }

    private static int banishLongLeg(CommandSourceStack source) throws CommandSyntaxException {
        ServerPlayer player = source.getPlayerOrException();
        ServerLevel level = player.serverLevel();
        int count = 0;

        for (LongLegEntity entity : level.getEntitiesOfClass(LongLegEntity.class, player.getBoundingBox().inflate(128))) {
            // TODO: Add visual effect
            entity.discard();
            count++;
        }

        if (count > 0) {
            LongLegMemory memory = LongLegMemory.get(level);
            memory.incrementBanishmentCount();
            source.sendSuccess(() -> net.minecraft.network.chat.Component.literal("It has been banished. It will remember this."), true);
        } else {
            source.sendFailure(net.minecraft.network.chat.Component.literal("It is not here."));
        }

        return count;
    }
}
