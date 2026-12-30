package dev.justhari.fastxp;

import java.util.function.BooleanSupplier;

final class Repeat {
    private boolean held;

    void release() { held = false; }

    void run(int rate, BooleanSupplier interact) {
        int attempts = held ? rate : Math.min(1, rate);
        held = true;
        for (int i = 0; i < attempts; i++) {
            if (!interact.getAsBoolean()) return;
        }
    }
}
