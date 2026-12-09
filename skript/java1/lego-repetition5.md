# LEGO-Figuren-Wiederholung 5: Schnittstellen (Interfaces)

| Schritt                               | Neues Konzept                                                                                        |
| ------------------------------------- | ---------------------------------------------------------------------------------------------------- |
| [Wiederholung 1](lego-repetition1.md) | Objekte erzeugen, Methoden aufrufen                                                                  |
| [Wiederholung 2](lego-repetition2.md) | Umstieg auf Datenkapselung: `private` Felder mit Gettern und Settern                                 |
| [Wiederholung 3](lego-repetition3.md) | Java API: Aufzählungen (Enums), `ArrayList`, Wrapper-Klassen, Einlesen aus einer Datei mit `Scanner` |
| [Wiederholung 4](lego-repetition4.md) | Vererbung, Up-/Downcast, dynamische Polymorphie                                                      |
| **Wiederholung 5**                    | **Schnittstellen (Interfaces): die `kann-etwas`-Beziehung**                                          |

Die Vererbung aus [Wiederholung 4](lego-repetition4.md) bildet die
_ist-ein_-Beziehung ab (`PirateFigure` **ist eine** `LegoFigure`). Ein Interface
ergänzt dazu eine _kann-etwas_-Beziehung, die quer zur Vererbungshierarchie
liegt.

Als Beispiel dient das Interface `Equippable`: Jede Figur, die ausgerüstet
werden kann, soll es realisieren. Da `LegoFigure` das Interface implementieren
wird, erben `PirateFigure` und `AstronautFigure` die Realisierung automatisch
mit. Im aktuellen Quellcode ist das Interface noch nicht umgesetzt — es folgt
mit Demo 34.

- `equip(tool)` soll ein Werkzeug in die nächste freie Hand legen.
- `isEquipped()` soll sagen, ob die Figur mindestens ein Werkzeug trägt.

## Zentrale Lernziele

- Ein Interface mit `interface` deklarieren und mit `implements` realisieren.
- Den Unterschied zwischen `extends` (_ist-ein_, Vererbung) und `implements`
  (_kann-etwas_, Realisierung) verstehen.
- **Polymorphie quer zur Hierarchie:** eine `ArrayList<Equippable>` kann Piraten
  und Astronauten gemischt enthalten, obwohl diese außer `LegoFigure` nichts
  gemeinsam haben.

## Klassendiagramm

Im Diagramm ist das neu zu implementierende Interface `Equippable` weiß
hervorgehoben; `LegoFigure` realisiert es (`implements`, gestrichelt), die
Subklassen erben weiterhin per `extends` (durchgezogen). Die vom Interface
stammenden Methoden `equip(...)` und `isEquipped()` sind in `LegoFigure`
aufgeführt. `AstronautFigure` überschreibt `equip(...)` und führt die Methode
deshalb ebenfalls auf; `isEquipped()` wird unverändert von `LegoFigure`
geerbt.

```mermaid
classDiagram
   direction TB

   class Equippable {
      <<interface>>
      +equip(tool: String) void
      +isEquipped() boolean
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
      +equip(tool: String) void
      +isEquipped() boolean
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
      +equip(tool: String) void
   }

   Equippable <|.. LegoFigure : implements
   LegoFigure <|-- PirateFigure : extends
   LegoFigure <|-- AstronautFigure : extends

   style Equippable fill:#fff,stroke:#000
```

## Quellcode

- `Demo34_Repetition5.java` — die Demo mit Interfaces
- `Interface.java` — das Interface
- [`LegoFigure.java`](../../src/main/java/model/LegoFigure.java) — realisiert das Interface
- [`PirateFigure.java`](../../src/main/java/model/PirateFigure.java) — erbt die Realisierung
- [`AstronautFigure.java`](../../src/main/java/model/AstronautFigure.java) — erbt die Realisierung
