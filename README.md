# Soccer Match Analytics CLI

A Java command-line application that parses soccer match event logs from CSV files and generates match summaries, team statistics, player statistics, and leaderboards.

## Features

- Parses soccer event logs from CSV files
- Computes goals, assists, shots, shot accuracy, passes, pass accuracy, fouls, and cards
- Generates team summaries and player leaderboards
- Uses an object-oriented event hierarchy for goals, shots, passes, fouls, cards, and substitutions
- Supports command-line file input

## Technologies Used

- Java 17
- Object-Oriented Programming
- File I/O
- Collections
- Exception Handling
- Data Aggregation

## Project Structure

```text
src/main/java/com/haashir/soccer/
├── Main.java
├── io/
│   └── CsvEventReader.java
├── model/
│   ├── Event.java
│   ├── EventType.java
│   ├── GoalEvent.java
│   ├── ShotEvent.java
│   ├── PassEvent.java
│   ├── FoulEvent.java
│   ├── CardEvent.java
│   ├── SubstitutionEvent.java
│   ├── Player.java
│   ├── Team.java
│   └── Match.java
└── stats/
    ├── StatsEngine.java
    └── Leaderboards.java
```

## CSV Format

```csv
minute,team,player,etype,aux1,aux2
8,Concordia FC,Ali Khan,GOAL,Amir Syed,
29,Polytech SC,Luca Costa,CARD,YELLOW,
46,Polytech SC,,SUB,Marco Ruiz,Diego Mena
```

## How to Run

Compile:

```bash
javac -d out $(find src/main/java -name "*.java")
```

Run with the sample CSV:

```bash
java -cp out com.haashir.soccer.Main data/sample_events.csv
```

You can also run it without an argument. It will use `data/sample_events.csv` by default:

```bash
java -cp out com.haashir.soccer.Main
```

## Example Output

```text
=== Match Summary ===
Concordia FC 2 - 1 Polytech SC

Home team stats:
Team: Concordia FC, Players: 3

Away team stats:
Team: Polytech SC, Players: 3

=== Leaderboards ===
Top scorers:
Concordia FC/Ali Khan - 1 goals
Concordia FC/Amir Syed - 1 goals
Polytech SC/Diego Mena - 1 goals
```

## Future Improvements

- Add expected goals (xG)
- Add possession tracking
- Export results to CSV
- Add unit tests
- Build a simple dashboard interface
