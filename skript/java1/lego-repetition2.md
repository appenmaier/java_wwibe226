# Wiederholung 2: Datenkapselung mit Gettern und Settern (LEGO-Figuren)

| Schritt | Neues Konzept |
| ------- | ------------- |
| [Wiederholung 1](lego-repetition1.md) | Objekte erzeugen, Methoden aufrufen, Aufzählungen (Enums) als Parameter |
| **Wiederholung 2** | **Umstieg auf Datenkapselung: `private` Felder mit Gettern und Settern** |
| [Wiederholung 3](lego-repetition3.md) | `ArrayList`, Einlesen aus einer Datei mit `Scanner` |
| [Wiederholung 4](lego-repetition4.md) | Vererbung, Up-/Downcast, dynamische Polymorphie |
| [Wiederholung 5](lego-repetition5.md) | Schnittstellen (Interfaces): die `kann-etwas`-Beziehung *(Demo 34 folgt)* |

---

In der zweiten Wiederholung ändert sich nicht *was* `LegoFigure` kann, sondern
*wie* von außen auf eine Figur zugegriffen wird. In einer einfachen Klasse
*könnte* man die Felder direkt zugänglich machen; hier werden sie bewusst
gekapselt:

- Alle Felder werden `private`, sodass sie von außen nicht mehr direkt gelesen
  oder geschrieben werden können.
- Der lesende Zugriff erfolgt über **Getter** (`getHead()`, `getLeftTool()`, …).
- Der schreibende Zugriff erfolgt über **Setter** (`setHeadGear(...)`, …), die
  einzige kontrollierte Stelle, an der sich der Zustand ändern lässt.
- Die festen Bausteine (`head`, `torso`, `legs`) bleiben `final` und erhalten
  nur Getter — sie werden einmalig im Konstruktor gesetzt.

Zentrale Lernziele:

- Das Prinzip der Datenkapselung (information hiding) verstehen.
- Den Unterschied zwischen direktem Feldzugriff (`figure.headGear = "..."`) und
  Zugriff über Methoden (`figure.setHeadGear("...")`) kennen.
- Erkennen, warum `final`-Felder keinen Setter haben.

Das folgende Diagramm hebt die Sichtbarkeiten hervor: Alle Felder sind `private`
(`-`), der Zugriff läuft über `public` (`+`) Getter und Setter.

```mermaid
classDiagram
   direction TB

   class LegoFigure {
      -head: LegoFigureHead #123;final#125;
      -torso: LegoFigureTorso #123;final#125;
      -legs: LegoFigureLegs #123;final#125;
      -headGear: String
      -leftTool: String
      -rightTool: String
      +getHead() LegoFigureHead
      +getTorso() LegoFigureTorso
      +getLegs() LegoFigureLegs
      +getHeadGear() String
      +getLeftTool() String
      +getRightTool() String
      +setHeadGear(headGear: String) void
      +setLeftTool(leftTool: String) void
      +setRightTool(rightTool: String) void
      +walk() void
      +executeAction(action: String) void
   }
```

---

**Quellcode zu diesem Schritt:**

- [`LegoFigure.java`](../../src/main/java/model/LegoFigure.java) — die gekapselte Modellklasse mit `private` Feldern, Gettern und Settern
