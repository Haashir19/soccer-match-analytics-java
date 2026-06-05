package com.haashir.soccer.model;

import java.util.*;

public class Match {
    private final Map<String, Team> teams = new LinkedHashMap<>();
    private final List<Event> events = new ArrayList<>();

    public Team getOrCreateTeam(String name) {
        return teams.computeIfAbsent(name, Team::new);
    }

    public Player getOrCreatePlayer(String team, String player) {
        Team t = getOrCreateTeam(team);
        return t.getOrCreatePlayer(player);
    }

    public void addEvent(Event e) {
        events.add(e);
        events.sort(Event::compareTo);
    }

    public List<Event> getEvents() {
        return Collections.unmodifiableList(events);
    }

    public Team getHomeTeam() {
        return teams.values().stream().findFirst().orElse(new Team("HOME"));
    }

    public Team getAwayTeam() {
        return teams.values().stream().skip(1).findFirst().orElse(new Team("AWAY"));
    }
}
