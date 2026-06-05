package com.haashir.soccer.stats;

import com.haashir.soccer.model.*;

import java.util.*;
import java.util.stream.Collectors;

public class StatsEngine {

    public static class PlayerStats {
        public int goals;
        public int assists;
        public int shots;
        public int shotsOnTarget;
        public int passes;
        public int passesCompleted;
        public int fouls;
        public int yellows;
        public int reds;

        public double shotAccuracy() {
            return shots == 0 ? 0.0 : (shotsOnTarget * 100.0 / shots);
        }

        public double passAccuracy() {
            return passes == 0 ? 0.0 : (passesCompleted * 100.0 / passes);
        }
    }

    private final Map<String, PlayerStats> perPlayer = new HashMap<>();
    private final Map<String, Integer> goalsByTeam = new HashMap<>();
    private final Map<String, Set<String>> playersByTeam = new HashMap<>();

    public void compute(Match match) {
        perPlayer.clear();
        goalsByTeam.clear();
        playersByTeam.clear();

        for (Event e : match.getEvents()) {
            if (e.getPlayer() != null && !e.getPlayer().isBlank() && !"-".equals(e.getPlayer())) {
                registerPlayer(e.getTeam(), e.getPlayer());
            }

            switch (e.getType()) {
                case GOAL -> {
                    GoalEvent g = (GoalEvent) e;
                    ps(g.getPlayer(), g.getTeam()).goals++;
                    goalsByTeam.merge(g.getTeam(), 1, Integer::sum);

                    if (g.getAssistPlayer() != null && !g.getAssistPlayer().isBlank()) {
                        registerPlayer(g.getTeam(), g.getAssistPlayer());
                        ps(g.getAssistPlayer(), g.getTeam()).assists++;
                    }
                }
                case SHOT -> {
                    ShotEvent s = (ShotEvent) e;
                    PlayerStats stats = ps(s.getPlayer(), s.getTeam());
                    stats.shots++;
                    if (s.isOnTarget()) stats.shotsOnTarget++;
                }
                case PASS -> {
                    PassEvent p = (PassEvent) e;
                    PlayerStats stats = ps(p.getPlayer(), p.getTeam());
                    stats.passes++;
                    if (p.isCompleted()) stats.passesCompleted++;
                }
                case FOUL -> ps(e.getPlayer(), e.getTeam()).fouls++;
                case CARD -> {
                    CardEvent c = (CardEvent) e;
                    PlayerStats stats = ps(e.getPlayer(), e.getTeam());

                    if (c.getCardType() == CardEvent.CardType.YELLOW) {
                        stats.yellows++;
                    } else {
                        stats.reds++;
                    }
                }
                case SUB -> {
                    SubstitutionEvent s = (SubstitutionEvent) e;
                    registerPlayer(e.getTeam(), s.getOutPlayer());
                    registerPlayer(e.getTeam(), s.getInPlayer());
                }
            }
        }
    }

    private void registerPlayer(String team, String player) {
        if (team == null || team.isBlank() || player == null || player.isBlank() || "-".equals(player)) return;
        playersByTeam.computeIfAbsent(team, k -> new LinkedHashSet<>()).add(player);
        perPlayer.computeIfAbsent(key(team, player), k -> new PlayerStats());
    }

    private PlayerStats ps(String player, String team) {
        registerPlayer(team, player);
        return perPlayer.computeIfAbsent(key(team, player), k -> new PlayerStats());
    }

    private String key(String team, String player) {
        return team + "/" + player;
    }

    public int getTeamGoals(String team) {
        return goalsByTeam.getOrDefault(team, 0);
    }

    public Map<String, PlayerStats> getPerPlayer() {
        return Collections.unmodifiableMap(perPlayer);
    }

    public Map<String, Set<String>> getPlayersByTeam() {
        return Collections.unmodifiableMap(playersByTeam);
    }

    public void printTeamSummary(String team) {
        Set<String> players = playersByTeam.getOrDefault(team, Set.of());
        System.out.printf("Team: %s, Players: %d%n", team, players.size());
        System.out.println("Player, G, A, Shots(SOT), Pass%(comp/att), Cards(Y/R)");
        for (String p : players) {
            PlayerStats s = perPlayer.getOrDefault(key(team, p), new PlayerStats());
            System.out.printf("%s, %d, %d, %d(%d), %.1f%%(%d/%d), %d/%d%n",
                    p, s.goals, s.assists, s.shots, s.shotsOnTarget,
                    s.passAccuracy(), s.passesCompleted, s.passes, s.yellows, s.reds);
        }
    }

    private List<Map.Entry<String, PlayerStats>> topBy(java.util.function.ToDoubleFunction<PlayerStats> metric, int k) {
        return perPlayer.entrySet().stream()
                .sorted((a, b) -> Double.compare(metric.applyAsDouble(b.getValue()), metric.applyAsDouble(a.getValue())))
                .limit(k)
                .collect(Collectors.toList());
    }

    public List<Map.Entry<String, PlayerStats>> topScorers(int k) {
        return perPlayer.entrySet().stream()
                .sorted((a, b) -> Integer.compare(b.getValue().goals, a.getValue().goals))
                .limit(k)
                .toList();
    }

    public List<Map.Entry<String, PlayerStats>> topAssists(int k) {
        return perPlayer.entrySet().stream()
                .sorted((a, b) -> Integer.compare(b.getValue().assists, a.getValue().assists))
                .limit(k)
                .toList();
    }

    public List<Map.Entry<String, PlayerStats>> topShotAccuracy(int k) {
        return topBy(PlayerStats::shotAccuracy, k);
    }

    public List<Map.Entry<String, PlayerStats>> topPassAccuracy(int k) {
        return topBy(PlayerStats::passAccuracy, k);
    }
}
