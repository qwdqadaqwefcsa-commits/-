package ru.creepypasta.longleg.world;

public class SummoningSickness {
    private static int sicknessTicks = 0;
    private static final int SICKNESS_DURATION = 600; // 30 seconds

    public static void start() {
        sicknessTicks = SICKNESS_DURATION;
    }

    public static boolean isActive() {
        return sicknessTicks > 0;
    }

    public static void tick() {
        if (sicknessTicks > 0) {
            sicknessTicks--;
        }
    }
}
