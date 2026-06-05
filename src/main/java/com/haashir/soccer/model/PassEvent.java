package com.haashir.soccer.model;

public class PassEvent extends Event {
    private final boolean completed;

    public PassEvent(int minute, String team, String player, boolean completed) {
        super(minute, team, player);
        this.completed = completed;
    }

    public boolean isCompleted() { return completed; }

    @Override
    public EventType getType() { return EventType.PASS; }
}
