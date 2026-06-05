package com.haashir.soccer.stats;

import java.util.Map;

public class Leaderboards {

    private static String fmtKey(String key) {
        return key;
    }

    public static void printTopScorers(StatsEngine stats, int k) {
        System.out.println("\nTop scorers:");
        for (Map.Entry<String, StatsEngine.PlayerStats> e : stats.topScorers(k)) {
            System.out.printf("%s - %d goals%n", fmtKey(e.getKey()), e.getValue().goals);
        }
    }

    public static void printTopAssists(StatsEngine stats, int k) {
        System.out.println("\nTop assists:");
        for (Map.Entry<String, StatsEngine.PlayerStats> e : stats.topAssists(k)) {
            System.out.printf("%s - %d assists%n", fmtKey(e.getKey()), e.getValue().assists);
        }
    }

    public static void printShotAccuracy(StatsEngine stats, int k) {
        System.out.println("\nBest shot accuracy:");
        for (Map.Entry<String, StatsEngine.PlayerStats> e : stats.topShotAccuracy(k)) {
            double acc = e.getValue().shotAccuracy();
            System.out.printf("%s - %.1f%%%n", fmtKey(e.getKey()), acc);
        }
    }

    public static void printPassAccuracy(StatsEngine stats, int k) {
        System.out.println("\nBest pass accuracy:");
        for (Map.Entry<String, StatsEngine.PlayerStats> e : stats.topPassAccuracy(k)) {
            double acc = e.getValue().passAccuracy();
            System.out.printf("%s - %.1f%%%n", fmtKey(e.getKey()), acc);
        }
    }
}
