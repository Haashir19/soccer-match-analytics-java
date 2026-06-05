package com.haashir.soccer.model;

public class Player {
    private final String name;
    private final String team;

    public Player(String name, String team) {
        this.name = name;
        this.team = team;
    }

    public String getName() { return name; }
    public String getTeam() { return team; }
}
