package com.haashir.soccer.io;

import com.haashir.soccer.model.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class CsvEventReader {

    // CSV format:
    // minute,team,player,etype,aux1,aux2
    // etype in {GOAL,SHOT,PASS,FOUL,CARD,SUB}
    // For SHOT: aux1=onTarget(true/false)
    // For PASS: aux1=completed(true/false)
    // For CARD: aux1=YELLOW/RED
    // For SUB: aux1=outPlayer, aux2=inPlayer (player column can be blank)
    // For GOAL: aux1=assistPlayer (optional, "-" if none)

    public static Match read(Path path) throws IOException {
        try (BufferedReader br = Files.newBufferedReader(path)) {
            String header = br.readLine();
            if (header == null) throw new IOException("Empty CSV file.");
            Match match = new Match();

            String line;
            while ((line = br.readLine()) != null) {
                if (line.isBlank()) continue;
                String[] parts = splitCsv(line);
                if (parts.length < 4) throw new IOException("Bad row: " + line);

                int minute = Integer.parseInt(parts[0].trim());
                String team = parts[1].trim();
                String player = parts[2].trim();
                String etype = parts[3].trim().toUpperCase();
                String aux1 = parts.length > 4 ? parts[4].trim() : "";
                String aux2 = parts.length > 5 ? parts[5].trim() : "";

                ensureTeamPlayer(match, team, player);
                switch (etype) {
                    case "GOAL" -> {
                        String assist = aux1.equals("-") ? null : (aux1.isBlank() ? null : aux1);
                        match.addEvent(new GoalEvent(minute, team, player, assist));
                    }
                    case "SHOT" -> {
                        boolean onTarget = parseBool(aux1);
                        match.addEvent(new ShotEvent(minute, team, player, onTarget));
                    }
                    case "PASS" -> {
                        boolean completed = parseBool(aux1);
                        match.addEvent(new PassEvent(minute, team, player, completed));
                    }
                    case "FOUL" -> match.addEvent(new FoulEvent(minute, team, player));
                    case "CARD" -> {
                        CardEvent.CardType ct;
                        if ("RED".equalsIgnoreCase(aux1)) {
                            ct = CardEvent.CardType.RED;
                        } else if ("YELLOW".equalsIgnoreCase(aux1)) {
                            ct = CardEvent.CardType.YELLOW;
                        } else {
                            throw new IOException("Invalid card type: " + aux1);
                        }
                        match.addEvent(new CardEvent(minute, team, player, ct));
                    }
                    case "SUB" -> {
                        String outP = aux1;
                        String inP = aux2;
                        ensureTeamPlayer(match, team, outP);
                        ensureTeamPlayer(match, team, inP);
                        match.addEvent(new SubstitutionEvent(minute, team, outP, inP));
                    }
                    default -> throw new IOException("Unknown event type: " + etype);
                }
            }
            return match;
        }
    }

    private static String[] splitCsv(String line) {
        return line.split(",", -1);
    }

    private static boolean parseBool(String s) throws IOException {
        if ("true".equalsIgnoreCase(s) || "1".equals(s) || "yes".equalsIgnoreCase(s)) {
            return true;
        }
        if ("false".equalsIgnoreCase(s) || "0".equals(s) || "no".equalsIgnoreCase(s)) {
            return false;
        }
        throw new IOException("Invalid boolean value: " + s);
    }

    private static void ensureTeamPlayer(Match match, String team, String player) {
        if (team == null || team.isBlank()) return;
        match.getOrCreateTeam(team);
        if (player != null && !player.isBlank() && !"-".equals(player)) {
            match.getOrCreatePlayer(team, player);
        }
    }
}
