package com.haashir.soccer.model;

public class SubstitutionEvent extends Event {
    private final String outPlayer;
    private final String inPlayer;

    public SubstitutionEvent(int minute, String team, String outPlayer, String inPlayer) {
        super(minute, team, "-");
        this.outPlayer = outPlayer;
        this.inPlayer = inPlayer;
    }

    public String getOutPlayer() { return outPlayer; }
    public String getInPlayer() { return inPlayer; }

    @Override
    public EventType getType() { return EventType.SUB; }
}
