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

Als Beispiel dient das Interface `Equippable`: Alles, was mit Werkzeugen
ausgerüstet werden kann, soll es realisieren. Das sind sowohl `LegoFigure`
(und damit über `extends` auch `PirateFigure` und `AstronautFigure`) als auch
die Klasse `Backpack`, die mit `LegoFigure` nichts zu tun hat.

- `equip(tool)` soll ein Werkzeug hinzufügen, sofern noch Platz ist.
- `isFullyEquipped()` soll sagen, ob keine weiteren Werkzeuge mehr aufgenommen
  werden können.

## Zentrale Lernziele

- Ein Interface mit `interface` deklarieren und mit `implements` realisieren.
- Den Unterschied zwischen `extends` (_ist-ein_, Vererbung) und `implements`
  (_kann-etwas_, Realisierung) verstehen.
- **Polymorphie quer zur Hierarchie:** eine `ArrayList<Equippable>` kann Figuren
  und Rucksäcke gemischt enthalten, obwohl diese keine gemeinsame Oberklasse
  (außer `Object`) haben.

## Klassendiagramm

Im Diagramm sind das Interface `Equippable` und die Klasse `Backpack` weiß
hervorgehoben. `LegoFigure` und `Backpack` realisieren das Interface
(`implements`, gestrichelt), die Subklassen von `LegoFigure` erben die
Realisierung weiterhin per `extends` (durchgezogen). Die vom Interface
stammenden Methoden `equip(...)` und `isFullyEquipped()` sind daher in
`LegoFigure` und `Backpack` aufgeführt.

```mermaid
classDiagram
   direction TB

   class Equippable {
      <<interface>>
      +equip(tool: String) void
      +isFullyEquipped() boolean
   }

   class Backpack {
      -tools: List~String~ #123;final#125;
      -maxSize: int #123;final#125;
      +Backpack(maxSize: int)
      +getTools() List~String~
      +equip(tool: String) void
      +isFullyEquipped() boolean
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
      +isFullyEquipped() boolean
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

   Equippable <|.. LegoFigure : implements
   Equippable <|.. Backpack : implements
   LegoFigure <|-- PirateFigure : extends
   LegoFigure <|-- AstronautFigure : extends

   style Equippable fill:#fff,stroke:#000
   style Backpack fill:#fff,stroke:#000
```

## Quellcode

- [`D34_Repetition5.java`](../../src/main/java/main/D34_Repetition5.java) — die Demo mit Interfaces und Polymorphie quer zur Hierarchie
- [`Equippable.java`](../../src/main/java/model/Equippable.java) — das Interface
- [`LegoFigure.java`](../../src/main/java/model/LegoFigure.java) — realisiert das Interface
- [`Backpack.java`](../../src/main/java/model/Backpack.java) — realisiert das Interface, ohne mit `LegoFigure` verwandt zu sein
- [`PirateFigure.java`](../../src/main/java/model/PirateFigure.java) — erbt die Realisierung
- [`AstronautFigure.java`](../../src/main/java/model/AstronautFigure.java) — erbt die Realisierung
