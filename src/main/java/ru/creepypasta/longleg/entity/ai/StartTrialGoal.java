package ru.creepypasta.longleg.entity.ai;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.ai.goal.Goal;
import ru.creepypasta.longleg.entity.custom.LongLegEntity;
import ru.creepypasta.longleg.trial.TrialManager;

import java.util.EnumSet;

public class StartTrialGoal extends Goal {
    private final LongLegEntity entity;
    private int cooldown = 0;
    private final int COOLDOWN_TICKS = 1200; // 1 minute cooldown

    public StartTrialGoal(LongLegEntity entity) {
        this.entity = entity;
        this.setFlags(EnumSet.of(Goal.Flag.MOVE, Goal.Flag.LOOK));
    }

    @Override
    public boolean canUse() {
        if (cooldown > 0) {
            --cooldown;
            return false;
        }
        // Condition to start a trial: entity has a target, is within a certain range, and no trial is active
        return this.entity.getTarget() != null &&
                this.entity.getTarget() instanceof ServerPlayer &&
                !TrialManager.isTrialActive() &&
                this.entity.distanceToSqr(this.entity.getTarget()) < 100.0D;
    }

    @Override
    public void start() {
        ServerPlayer player = (ServerPlayer) this.entity.getTarget();
        if (player != null) {
            TrialManager.startTrial(player);
        }
        this.cooldown = COOLDOWN_TICKS;
    }

    @Override
    public boolean canContinueToUse() {
        // This goal is instantaneous, it just triggers the trial.
        return false;
    }
}
