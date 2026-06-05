package com.haashir.soccer.model;

public class FoulEvent extends Event {
    public FoulEvent(int minute, String team, String player) {
        super(minute, team, player);
    }

    @Override
    public EventType getType() { return EventType.FOUL; }
}
