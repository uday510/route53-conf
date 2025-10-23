package com.app;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        DnsPlan plan1 = new DnsPlan(1, "10.0.0.11");
        DnsPlan plan2 = new DnsPlan(2, "10.0.0.42");

        DNSEnactor enactorA = new DNSEnactor("Enactor-A", plan1);
        DNSEnactor enactorB = new DNSEnactor("Enactor-B", plan2);

        enactorA.applyPlanAsync();
        Thread.sleep(200);
        enactorB.applyPlanAsync();

        Thread.sleep(2000);
        System.out.println("Final DNS Record: " + Route53Store.getCurrentPlan());

        enactorA.shutdown();
        enactorB.shutdown();
    }
}
