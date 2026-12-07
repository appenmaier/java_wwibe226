# Wiederholung 4: Vererbung und Polymorphie (LEGO-Figuren)

| Schritt | Neues Konzept |
| ------- | ------------- |
| [Wiederholung 1](lego-repetition1.md) | Objekte erzeugen, Methoden aufrufen, Aufzählungen (Enums) als Parameter |
| [Wiederholung 2](lego-repetition2.md) | Umstieg auf Datenkapselung: `private` Felder mit Gettern und Settern |
| [Wiederholung 3](lego-repetition3.md) | `ArrayList`, Einlesen aus einer Datei mit `Scanner` |
| **Wiederholung 4** | **Vererbung, Up-/Downcast, dynamische Polymorphie** |
| [Wiederholung 5](lego-repetition5.md) | Schnittstellen (Interfaces): die `kann-etwas`-Beziehung *(Demo 34 folgt)* |

---

In der vierten Wiederholung wächst die Welt um zwei Spezialisierungen:
`PirateFigure` und `AstronautFigure` erben von `LegoFigure`. Beide überschreiben
`walk()` und fügen eigenes Verhalten hinzu.

- Ein `PirateFigure` mit `LegoFigureLegs.PIRATE` (Holzbein) ist zu Beginn der
  Piratenkapitän und *humpelt* beim Laufen.
- Ein `AstronautFigure` erhält im Konstruktor einen Scanner als Werkzeug und
  *schwebt* bei vorhandenem Jetpack statt zu laufen.

Zentrale Lernziele:

- Vererbung mit `extends` und Aufruf des Oberklassen-Konstruktors (`super(...)`).
- Überschreiben von Methoden (`@Override walk()`).
- **Upcast:** Eine Subklasse in eine `ArrayList<LegoFigure>` legen.
- **Dynamische Polymorphie:** `figure.walk()` ruft je nach echtem Typ die
  passende Implementierung auf.
- **Downcast** mit `instanceof` (klassisch und als Pattern Matching), um
  subklassenspezifische Methoden wie `depose()` oder `setJetPack(...)` zu nutzen.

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

   class PirateFigure {
      -isPirateCaptain: boolean
      +depose() void
      +isPirateCaptain() boolean
      +walk() void
   }

   class AstronautFigure {
      -hasJetPack: boolean
      +setJetPack(hasJetPack: boolean) void
      +hasJetPack() boolean
      +walk() void
   }

   LegoFigure <|-- PirateFigure : extends
   LegoFigure <|-- AstronautFigure : extends
```

---

**Quellcode zu diesem Schritt:**

- [`D32_Repetition4.java`](../../src/main/java/main/D32_Repetition4.java) — die Demo mit Up-/Downcast und Polymorphie
- [`LegoFigure.java`](../../src/main/java/model/LegoFigure.java) — die Oberklasse
- [`PirateFigure.java`](../../src/main/java/model/PirateFigure.java) — Subklasse: Pirat
- [`AstronautFigure.java`](../../src/main/java/model/AstronautFigure.java) — Subklasse: Astronaut
