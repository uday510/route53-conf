package com.app;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class DNSEnactor {
    private final DnsPlan plan;
    private final String name;
    private final ExecutorService executor = Executors.newSingleThreadExecutor();

    public DNSEnactor(String name, DnsPlan plan) {
        this.name = name;
        this.plan = plan;
    }

    void applyPlanAsync() {
        Callable<Void> planner = () -> {
            System.out.println(name + " started applying " + plan);

            DnsPlan current = Route53Store.getCurrentPlan();

            if (current == null || plan.getVersion() > current.getVersion()) {
                try {
                    Thread.sleep((long) (Math.random() * 1000));
                } catch (InterruptedException ignored) {}

                Route53Store.applyPlan(plan);
                System.out.println(name + " applied " + plan);
            } else {
                System.out.println("skipped outdated plan");
            }

            return null;
        };

        executor.submit(planner);
    }

    void shutdown() {
        executor.shutdown();
    }

}
