package com.haashir.soccer.model;

public class CardEvent extends Event {
    public enum CardType { YELLOW, RED }
    private final CardType type;

    public CardEvent(int minute, String team, String player, CardType type) {
        super(minute, team, player);
        this.type = type;
    }

    public CardType getCardType() { return type; }

    @Override
    public EventType getType() { return EventType.CARD; }
}
