# Wiederholung 3: Viele Figuren aus einer Datei (LEGO-Figuren)

| Schritt | Neues Konzept |
| ------- | ------------- |
| [Wiederholung 1](lego-repetition1.md) | Objekte erzeugen, Methoden aufrufen, Aufzählungen (Enums) als Parameter |
| [Wiederholung 2](lego-repetition2.md) | Umstieg auf Datenkapselung: `private` Felder mit Gettern und Settern |
| **Wiederholung 3** | **`ArrayList`, Einlesen aus einer Datei mit `Scanner`** |
| [Wiederholung 4](lego-repetition4.md) | Vererbung, Up-/Downcast, dynamische Polymorphie |
| [Wiederholung 5](lego-repetition5.md) | Schnittstellen (Interfaces): die `kann-etwas`-Beziehung *(Demo 34 folgt)* |

---

In der dritten Wiederholung bleibt die Modellklasse `LegoFigure` unverändert.
Neu ist der Umgang mit *vielen* Figuren: Diese werden nicht mehr einzeln im Code
erzeugt, sondern zeilenweise aus der Datei `legofigures.txt` eingelesen und in
einer `ArrayList<LegoFigure>` gesammelt.

Jede Zeile hat das Format `HEAD;TORSO;LEGS;COUNT`, zum Beispiel:

```
DEFAULT;ASTRONAUT;DEFAULT;2
PIRATE;PIRATE;PIRATE;1
```

Zentrale Lernziele:

- Eine Datei mit `Scanner` zeilenweise lesen.
- Eine Zeile mit `split(";")` in ihre Bestandteile zerlegen.
- Aus einem String mit `Enum.valueOf(...)` den passenden Enum-Wert gewinnen.
- Mehrere Objekte in einer `ArrayList` verwalten und mit einer Schleife
  durchlaufen.

Das Klassendiagramm bleibt das von Schritt 2 (gekapseltes `LegoFigure`); hinzu
kommt die Demo-Klasse, die die Figuren aus der Datei erzeugt und in einer Liste
hält.

```mermaid
classDiagram
   direction TB

   class D29_Repetition3 {
      +main(args: String[]) void$
      +readLegoFigures(file: File) ArrayList~LegoFigure~$
   }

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

   D29_Repetition3 ..> LegoFigure : erzeugt
   D29_Repetition3 "1" o-- "*" LegoFigure : ArrayList
```

---

**Quellcode zu diesem Schritt:**

- [`D29_Repetition3.java`](../../src/main/java/main/D29_Repetition3.java) — die Demo mit `readLegoFigures(...)`
- [`LegoFigure.java`](../../src/main/java/model/LegoFigure.java) — die Modellklasse
- [`legofigures.txt`](../../src/main/resources/legofigures.txt) — die eingelesene Datendatei
