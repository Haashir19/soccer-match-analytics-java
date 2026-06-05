package com.haashir.soccer.model;

import java.util.*;

public class Team {
    private final String name;
    private final Map<String, Player> roster = new HashMap<>();

    public Team(String name) {
        this.name = name;
    }

    public String getName() { return name; }

    public Player getOrCreatePlayer(String playerName) {
        return roster.computeIfAbsent(playerName, p -> new Player(p, name));
    }

    public Collection<Player> getPlayers() {
        return Collections.unmodifiableCollection(roster.values());
    }
}
