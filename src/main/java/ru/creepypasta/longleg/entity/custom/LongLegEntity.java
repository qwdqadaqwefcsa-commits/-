package ru.creepypasta.longleg.entity.custom;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.*;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import ru.creepypasta.longleg.entity.ai.StartTrialGoal;
import ru.creepypasta.longleg.util.ModDamageSources;
import ru.creepypasta.longleg.world.saveddata.LongLegMemory;

import javax.annotation.Nullable;
import java.util.UUID;

public class LongLegEntity extends Monster {
    private static final UUID ANGER_HEALTH_BOOST_ID = UUID.fromString("b8a8b1a2-9b9c-4a3d-8b3a-4a8b1a29b9c4");
    private static final UUID ANGER_DAMAGE_BOOST_ID = UUID.fromString("c8a8b1a2-9b9c-4a3d-8b3a-4a8b1a29b9c5");


    public LongLegEntity(EntityType<? extends Monster> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
    }

    @Override
    public boolean doHurtTarget(Entity pEntity) {
        DamageSource damageSource = new DamageSource(this.level().registryAccess().registryOrThrow(net.minecraft.core.registries.Registries.DAMAGE_TYPE).getHolderOrThrow(ModDamageSources.LONG_LEG_MAGIC), this);
        return pEntity.hurt(damageSource, (float)this.getAttributeValue(Attributes.ATTACK_DAMAGE));
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor pLevel, DifficultyInstance pDifficulty, MobSpawnType pReason, @Nullable SpawnGroupData pSpawnData, @Nullable CompoundTag pDataTag) {
        if(pLevel instanceof ServerLevel) {
            LongLegMemory memory = LongLegMemory.get((ServerLevel) pLevel);
            if (memory.getBanishmentCount() > 0) {
                this.setPersistenceRequired();
                AttributeInstance health = this.getAttribute(Attributes.MAX_HEALTH);
                AttributeInstance damage = this.getAttribute(Attributes.ATTACK_DAMAGE);

                if (health != null) {
                    health.removeModifier(ANGER_HEALTH_BOOST_ID);
                    health.addPermanentModifier(new AttributeModifier(ANGER_HEALTH_BOOST_ID, "Anger health boost", 100.0D, AttributeModifier.Operation.ADDITION));
                }
                if (damage != null) {
                    damage.removeModifier(ANGER_DAMAGE_BOOST_ID);
                    damage.addPermanentModifier(new AttributeModifier(ANGER_DAMAGE_BOOST_ID, "Anger damage boost", 5.0D, AttributeModifier.Operation.ADDITION));
                }
                this.heal(100.0F); // Heal to new max health
            }
        }
        return super.finalizeSpawn(pLevel, pDifficulty, pReason, pSpawnData, pDataTag);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(0, new FloatGoal(this));
        this.goalSelector.addGoal(1, new StartTrialGoal(this));
        this.goalSelector.addGoal(2, new MeleeAttackGoal(this, 1.2D, false));
        this.goalSelector.addGoal(3, new WaterAvoidingRandomStrollGoal(this, 1.0D));
        this.goalSelector.addGoal(4, new LookAtPlayerGoal(this, Player.class, 8.0F));
        this.goalSelector.addGoal(5, new RandomLookAroundGoal(this));

        this.targetSelector.addGoal(1, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 200.0D)
                .add(Attributes.MOVEMENT_SPEED, 0.4D)
                .add(Attributes.ATTACK_DAMAGE, 7.0D)
                .add(Attributes.FOLLOW_RANGE, 64.0D);
    }
}
