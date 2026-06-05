package com.haashir.soccer;

import com.haashir.soccer.io.CsvEventReader;
import com.haashir.soccer.model.Match;
import com.haashir.soccer.stats.Leaderboards;
import com.haashir.soccer.stats.StatsEngine;

import java.nio.file.Path;

public class Main {
    public static void main(String[] args) {
        try {
            String dataPath = args.length > 0 ? args[0] : "data/sample_events.csv";
            Match match = CsvEventReader.read(Path.of(dataPath));

            StatsEngine statsEngine = new StatsEngine();
            statsEngine.compute(match);

            System.out.println("=== Match Summary ===");
            System.out.printf("%s %d - %d %s%n",
                    match.getHomeTeam().getName(),
                    statsEngine.getTeamGoals(match.getHomeTeam().getName()),
                    statsEngine.getTeamGoals(match.getAwayTeam().getName()),
                    match.getAwayTeam().getName());

            System.out.println("\nHome team stats:");
            statsEngine.printTeamSummary(match.getHomeTeam().getName());

            System.out.println("\nAway team stats:");
            statsEngine.printTeamSummary(match.getAwayTeam().getName());

            System.out.println("\n=== Leaderboards ===");
            Leaderboards.printTopScorers(statsEngine, 5);
            Leaderboards.printTopAssists(statsEngine, 5);
            Leaderboards.printShotAccuracy(statsEngine, 5);
            Leaderboards.printPassAccuracy(statsEngine, 5);

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
