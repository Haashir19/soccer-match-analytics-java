package com.haashir.soccer.model;

public class ShotEvent extends Event {
    private final boolean onTarget;

    public ShotEvent(int minute, String team, String player, boolean onTarget) {
        super(minute, team, player);
        this.onTarget = onTarget;
    }

    public boolean isOnTarget() { return onTarget; }

    @Override
    public EventType getType() { return EventType.SHOT; }
}
