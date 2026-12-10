# Aufgabe 3 (32 Punkte)

1. Erstelle die Klassen **TrackDetails** (5 Punkte) und **DjSet** (18 Punkte) anhand des abgebildeten Klassendiagramms. Die Klassen **Track** und **TrackStyle** sind bereits vollständig implementiert und müssen nicht erstellt werden.

2. Erstelle die ausführbare Klasse **MainClass** (9 Punkte) wie folgt: Erstelle das DJ-Set **Trance Classics** sowie die drei Tracks **Sandstorm** (Interpret Darude, Uplifting Trance, 136 BPM, 225 Sekunden), **Adagio for Strings** (Interpret Tiësto, Uplifting Trance, 138 BPM, 420 Sekunden) und **Children** (Interpret Robert Miles, Dream Trance, 136 BPM, 237 Sekunden), füge dem DJ-Set die 3 Tracks hinzu und lasse Dir dynamisch alle Uplifting-Trance-Tracks sowie die durchschnittliche BPM aller Tracks auf der Konsole ausgeben.

## Hinweise zur Klasse _DjSet_

- Die Methode **void addTrack(track: Track)** soll der Trackliste den eingehenden Track hinzufügen (1 Punkt)
- Die Methode **List<Track> getTracksByStyle(style: TrackStyle)** soll alle Tracks mit dem eingehenden Stil zurückgeben (4 Punkte)
- Die Methode **double getAverageBpm()** soll die durchschnittliche BPM aller Tracks zurückgeben; hat das DJ-Set keine Tracks, soll **0** zurückgegeben werden (6,5 Punkte)
- Die Methode **String toString()** soll das DJ-Set in der Form **[Name] ([Anzahl der Tracks] Tracks): [Tracks]** zurückgeben (1,5 Punkte)

## Klassendiagramm

```mermaid
classDiagram
    DjSet o-- Track
    Track o-- TrackStyle
    Track o-- TrackDetails

    class DjSet {
        -name: String #123;final#125;
        -tracks: List~Track~ #123;final#125;
        +DjSet(name: String)
        +getName() String
        +getTracks() List~Track~
        +addTrack(track: Track) void
        +getTracksByStyle(style: TrackStyle) List~Track~
        +getAverageBpm() double
        +toString() String
    }

    class Track {
        -title: String #123;final#125;
        -artist: String #123;final#125;
        -style: TrackStyle #123;final#125;
        -details: TrackDetails
        +Track(title: String, artist: String, style: TrackStyle)
        +setDetails(details: TrackDetails) void
        +getTitle() String
        +getArtist() String
        +getStyle() TrackStyle
        +getDetails() TrackDetails
    }

    class TrackDetails {
        -bpm: int #123;final#125;
        -durationInSeconds: int #123;final#125;
        +TrackDetails(bpm: int, durationInSeconds: int)
        +getBpm() int
        +getDurationInSeconds() int
    }

    class TrackStyle {
        <<enumeration>>
        UPLIFTING_TRANCE
        PROGRESSIVE_TRANCE
        PSYTRANCE
        DREAM_TRANCE
        -description: String #123;final#125;
    }

    style DjSet fill:#fff,stroke:#000
    style TrackDetails fill:#fff,stroke:#000
```
