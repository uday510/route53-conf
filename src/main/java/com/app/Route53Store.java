package com.app;

import java.util.concurrent.atomic.AtomicReference;

public class Route53Store {

    private static final AtomicReference<DnsPlan> currentPlan = new AtomicReference<>();

    public static void applyPlan(DnsPlan plan) {
        currentPlan.set(plan);
    }

    public static DnsPlan getCurrentPlan() {
        return currentPlan.get();
    }
}
