package com.haashir.soccer.model;

public abstract class Event implements Comparable<Event> {
    protected final int minute;
    protected final String team;
    protected final String player;

    protected Event(int minute, String team, String player) {
        this.minute = minute;
        this.team = team;
        this.player = player;
    }

    public int getMinute() { return minute; }
    public String getTeam() { return team; }
    public String getPlayer() { return player; }

    public abstract EventType getType();

    @Override
    public int compareTo(Event o) {
        return Integer.compare(this.minute, o.minute);
    }
}
