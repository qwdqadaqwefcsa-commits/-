package ru.creepypasta.longleg.world.saveddata;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.storage.DimensionDataStorage;
import ru.creepypasta.longleg.LongLegMod;

public class LongLegMemory extends SavedData {
    private int banishmentCount = 0;

    public int getBanishmentCount() {
        return banishmentCount;
    }

    public void incrementBanishmentCount() {
        this.banishmentCount++;
        setDirty(); // Mark for saving
    }

    @Override
    public CompoundTag save(CompoundTag nbt) {
        nbt.putInt("banishmentCount", this.banishmentCount);
        return nbt;
    }

    public static LongLegMemory load(CompoundTag nbt) {
        LongLegMemory memory = new LongLegMemory();
        memory.banishmentCount = nbt.getInt("banishmentCount");
        return memory;
    }

    public static LongLegMemory get(ServerLevel world) {
        DimensionDataStorage storage = world.getDataStorage();
        // The factory methods create a new instance if it doesn't exist
        return storage.computeIfAbsent(LongLegMemory::load, LongLegMemory::new, LongLegMod.MODID + "_memory");
    }
}
