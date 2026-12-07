# Wiederholung 1: Objekte und Aufzählungen (LEGO-Figuren)

Dies ist der erste von mehreren aufeinander aufbauenden Schritten durch die
LEGO-Figuren. Jede Wiederholung fügt ein neues Konzept hinzu; die
Klassendiagramme zeigen den jeweiligen Stand der Modellklassen.

| Schritt | Neues Konzept |
| ------- | ------------- |
| **Wiederholung 1** | **Objekte erzeugen, Methoden aufrufen, Aufzählungen (Enums) als Parameter** |
| [Wiederholung 2](lego-repetition2.md) | Umstieg auf Datenkapselung: `private` Felder mit Gettern und Settern |
| [Wiederholung 3](lego-repetition3.md) | `ArrayList`, Einlesen aus einer Datei mit `Scanner` |
| [Wiederholung 4](lego-repetition4.md) | Vererbung, Up-/Downcast, dynamische Polymorphie |
| [Wiederholung 5](lego-repetition5.md) | Schnittstellen (Interfaces): die `kann-etwas`-Beziehung *(Demo 34 folgt)* |

---

In der ersten Wiederholung gibt es eine einzige Modellklasse `LegoFigure`. Eine
Figur setzt sich aus drei festen Bausteinen zusammen — Kopf, Torso und Beine —,
die jeweils über eine eigene Aufzählung (Enum) beschrieben werden. Kopfbedeckung
und Werkzeuge lassen sich nachträglich setzen.

Zentrale Lernziele:

- Ein Objekt mit dem Konstruktor erzeugen (`new LegoFigure(...)`).
- Enum-Werte als Argumente übergeben (`LegoFigureTorso.KNIGHT`).
- Methoden auf einem Objekt aufrufen (`walk()`, `executeAction(...)`).
- Beobachten, dass bei zwei Setter-Aufrufen der letzte gewinnt
  (`setRightTool("Axe")` wird von `setRightTool("Sword")` überschrieben).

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
      +setHeadGear(headGear: String) void
      +setLeftTool(leftTool: String) void
      +setRightTool(rightTool: String) void
      +walk() void
      +executeAction(action: String) void
   }

   class LegoFigureHead {
      <<enumeration>>
      DEFAULT
      PIRATE
   }

   class LegoFigureTorso {
      <<enumeration>>
      ASTRONAUT
      KNIGHT
      PIRATE
      OUTLAW
   }

   class LegoFigureLegs {
      <<enumeration>>
      DEFAULT
      PIRATE
      -leftLeg: String #123;final#125;
      -rightLeg: String #123;final#125;
   }

   LegoFigure --> LegoFigureHead : head
   LegoFigure --> LegoFigureTorso : torso
   LegoFigure --> LegoFigureLegs : legs
```

---

**Quellcode zu diesem Schritt:**

- [`D19_Repetition1.java`](../../src/main/java/main/D19_Repetition1.java) — die Demo
- [`LegoFigure.java`](../../src/main/java/model/LegoFigure.java) — die Modellklasse
- [`LegoFigureHead.java`](../../src/main/java/model/LegoFigureHead.java) — Enum: Kopf
- [`LegoFigureTorso.java`](../../src/main/java/model/LegoFigureTorso.java) — Enum: Torso
- [`LegoFigureLegs.java`](../../src/main/java/model/LegoFigureLegs.java) — Enum: Beine
