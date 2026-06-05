package com.haashir.soccer.model;

public class GoalEvent extends Event {
    private final String assistPlayer;

    public GoalEvent(int minute, String team, String scorer, String assistPlayer) {
        super(minute, team, scorer);
        this.assistPlayer = assistPlayer;
    }

    public String getAssistPlayer() { return assistPlayer; }

    @Override
    public EventType getType() { return EventType.GOAL; }
}
