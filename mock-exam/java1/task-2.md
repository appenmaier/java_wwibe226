# Aufgabe 2 (22 Punkte)

Erstelle die Klasse **WindDice** (5,5 Punkte) sowie die ausführbare Klasse **MainClass** (16,5 Punkte) anhand des abgebildeten Klassendiagramms. Die Klassen **Wind** und **SkiJumper** sind bereits vollständig implementiert und müssen nicht erstellt werden. Orientiere Dich bei der Konsolenausgabe am abgebildeten Beispiel.

## Hinweis zur Klasse _WindDice_

Die Methode **Wind rollTheDice()** soll mit einem Zufallszahlenwürfel von 0 bis 5 würfeln und anhand der gewürfelten Zahl einen Wind zurückgeben: bei einer **0** Rückenwind, bei einer **1**, **2** oder **3** Windstille und bei einer **4** oder **5** Gegenwind.

## Spielablauf

- Zu Beginn des Wettkampfs soll die Anzahl der Skispringer eingegeben werden; die Anzahl muss nicht überprüft werden
- Anschließend sollen die Namen aller Skispringer eingegeben werden; die Skispringer sollen in einer Liste gespeichert werden
- Der Wettkampf besteht aus **3 Runden**; in jeder Runde springt jeder Skispringer einmal
- Bei jedem Sprung soll zunächst der Wind gewürfelt werden; die Sprungweite ergibt sich aus einer zufälligen Weite zwischen **80** und **120** Metern (jeweils einschließlich) zuzüglich des Weitenbonus des gewürfelten Windes und soll zur Gesamtweite des Skispringers addiert werden
- Nach jedem Sprung sollen die aktuelle Gesamtweite des Skispringers, die zufällige Weite des Sprungs, der Weitenbonus des Windes und die Bezeichnung des Windes ausgegeben werden
- Abschließend soll der Skispringer mit der größten Gesamtweite als Gewinner ausgegeben werden; bei Gleichstand gewinnt der Skispringer, der in der Eingabereihenfolge zuerst kam

## Beispielhafte Konsolenausgabe

```
Wie viele Skispringer nehmen teil? 2
Name des Skispringers: Anna
Name des Skispringers: Bob

Runde 1:
Anna: Gesamtweite 98 m (Weite 98 m, Bonus 0 m, Windstille)
Bob: Gesamtweite 91 m (Weite 96 m, Bonus -5 m, Rückenwind)

Runde 2:
Anna: Gesamtweite 205 m (Weite 102 m, Bonus 5 m, Gegenwind)
Bob: Gesamtweite 179 m (Weite 88 m, Bonus 0 m, Windstille)

Runde 3:
Anna: Gesamtweite 299 m (Weite 99 m, Bonus -5 m, Rückenwind)
Bob: Gesamtweite 282 m (Weite 98 m, Bonus 5 m, Gegenwind)

Anna gewinnt!
```

## Klassendiagramm

```mermaid
classDiagram
    MainClass o-- SkiJumper
    MainClass o-- WindDice
    WindDice o-- Wind

    class MainClass {
        +main(args: String[]) void$
    }

    class SkiJumper {
        -name: String #123;final#125;
        -totalDistanceInMeters: int
        +SkiJumper(name: String)
        +getName() String
        +getTotalDistanceInMeters() int
        +addDistance(distanceInMeters: int) void
    }

    class WindDice {
        +rollTheDice() Wind
    }

    class Wind {
        <<enumeration>>
        TAILWIND
        CALM
        HEADWIND
        -description: String #123;final#125;
        -distanceBonusInMeters: int #123;final#125;
    }

    style MainClass fill:#fff,stroke:#000
    style WindDice fill:#fff,stroke:#000
```
