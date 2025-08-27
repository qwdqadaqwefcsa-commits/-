package ru.creepypasta.longleg.trial;

import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import ru.creepypasta.longleg.util.ModDamageSources;
import ru.creepypasta.longleg.world.saveddata.LongLegMemory;

public class TrialManager {
    private static ServerPlayer activePlayer = null;
    private static BlockPos originalPos = null;
    private static ResourceKey<Level> originalDimension = null;

    private static int trialTicks = 0;
    private static int DONT_MOVE_DURATION = 200; // 10 seconds
    private static final BlockPos TRIAL_ARENA_POS = new BlockPos(0, 200, 0);

    public static boolean isTrialActive() {
        return activePlayer != null;
    }

    public static void startTrial(ServerPlayer player) {
        if (isTrialActive()) return;

        activePlayer = player;
        originalPos = player.blockPosition();
        originalDimension = player.level().dimension();
        ServerLevel level = player.serverLevel();

        LongLegMemory memory = LongLegMemory.get(level);
        if (memory.getBanishmentCount() > 0) {
            DONT_MOVE_DURATION = 400; // 20 seconds if banished before
        } else {
            DONT_MOVE_DURATION = 200;
        }

        // Create the platform
        for (int x = -10; x <= 10; x++) {
            for (int z = -10; z <= 10; z++) {
                level.setBlock(TRIAL_ARENA_POS.offset(x, -1, z), Blocks.STONE.defaultBlockState(), 3);
            }
        }

        // Teleport player
        player.teleportTo(player.server.getLevel(Level.OVERWORLD), TRIAL_ARENA_POS.getX(), TRIAL_ARENA_POS.getY(), TRIAL_ARENA_POS.getZ(), player.getYRot(), player.getXRot());

        // Send instructions
        activePlayer.sendSystemMessage(net.minecraft.network.chat.Component.literal("DO NOT MOVE."));

        trialTicks = DONT_MOVE_DURATION;
    }

    public static void tick() {
        if (!isTrialActive()) return;

        // Trial logic here
        trialTicks--;

        if (trialTicks <= 0) {
            // Success
            endTrial(true);
            return;
        }

        // Check for failure (e.g., moving)
        if (activePlayer.blockPosition().distSqr(TRIAL_ARENA_POS) > 2) { // Moved too far
            endTrial(false);
        }
    }

    public static void endTrial(boolean success) {
        if (!isTrialActive()) return;

        ServerLevel level = activePlayer.serverLevel();

        if (success) {
            activePlayer.sendSystemMessage(net.minecraft.network.chat.Component.literal("You have passed."));
            // Teleport back
            activePlayer.teleportTo(activePlayer.server.getLevel(originalDimension), originalPos.getX(), originalPos.getY(), originalPos.getZ(), activePlayer.getYRot(), activePlayer.getXRot());
        } else {
            activePlayer.sendSystemMessage(net.minecraft.network.chat.Component.literal("You have failed."));
            // Kill player
            DamageSource damageSource = new DamageSource(level.registryAccess().registryOrThrow(net.minecraft.core.registries.Registries.DAMAGE_TYPE).getHolderOrThrow(ModDamageSources.LONG_LEG_MAGIC));
            activePlayer.hurt(damageSource, Float.MAX_VALUE);
        }

        // Clean up arena
        for (int x = -10; x <= 10; x++) {
            for (int z = -10; z <= 10; z++) {
                level.setBlock(TRIAL_ARENA_POS.offset(x, -1, z), Blocks.AIR.defaultBlockState(), 3);
            }
        }

        // Reset state
        activePlayer = null;
        originalPos = null;
        originalDimension = null;
        trialTicks = 0;
    }
}
