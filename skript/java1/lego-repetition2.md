# LEGO-Figuren-Wiederholung 2: Datenkapselung mit Gettern und Settern

| Schritt                               | Neues Konzept                                                                                        |
| ------------------------------------- | ---------------------------------------------------------------------------------------------------- |
| [Wiederholung 1](lego-repetition1.md) | Objekte erzeugen, Methoden aufrufen                                                                  |
| **Wiederholung 2**                    | **Umstieg auf Datenkapselung: `private` Felder mit Gettern und Settern**                             |
| [Wiederholung 3](lego-repetition3.md) | Java API: Aufzählungen (Enums), `ArrayList`, Wrapper-Klassen, Einlesen aus einer Datei mit `Scanner` |
| [Wiederholung 4](lego-repetition4.md) | Vererbung, Up-/Downcast, dynamische Polymorphie                                                      |
| [Wiederholung 5](lego-repetition5.md) | Schnittstellen (Interfaces): die `kann-etwas`-Beziehung                                              |

In der zweiten Wiederholung ändert sich nicht _was_ `LegoFigure` kann, sondern
_wie_ von außen auf eine Figur zugegriffen wird. In einer einfachen Klasse
_könnte_ man die Felder direkt zugänglich machen; hier werden sie bewusst
gekapselt:

- Alle Felder werden `private`, sodass sie von außen nicht mehr direkt gelesen
  oder geschrieben werden können.
- Der lesende Zugriff erfolgt über **Getter** (`getHead()`, `getLeftTool()`, …).
- Der schreibende Zugriff erfolgt über **Setter** (`setHeadGear(...)`, …), die
  einzige kontrollierte Stelle, an der sich der Zustand ändern lässt.
- Die festen Bausteine (`head`, `torso`, `legs`) bleiben `final` und erhalten
  nur Getter — sie werden einmalig im Konstruktor gesetzt.

## Zentrale Lernziele

- Das Prinzip der Datenkapselung (information hiding) verstehen.
- Den Unterschied zwischen direktem Feldzugriff (`figure.headGear = "..."`) und
  Zugriff über Methoden (`figure.setHeadGear("...")`) kennen.
- Erkennen, warum `final`-Felder keinen Setter haben.

## Aufbau der Klasse `LegoFigure`

Die folgenden Tabellen heben die Sichtbarkeiten hervor: Alle Attribute sind
`private`, der Zugriff läuft über `public` Getter und Setter.

**Attribute**

| Sichtbarkeit | Attribut    | Typ              | Getter           | Setter              |
| ------------ | ----------- | ---------------- | ---------------- | ------------------- |
| `private`    | `head`      | `String`         | `getHead()`      | — (`final`)         |
| `private`    | `torso`     | `String`         | `getTorso()`     | — (`final`)         |
| `private`    | `legs`      | `LegoFigureLegs` | `getLegs()`      | — (`final`)         |
| `private`    | `headGear`  | `String`         | `getHeadGear()`  | `setHeadGear(...)`  |
| `private`    | `leftTool`  | `String`         | `getLeftTool()`  | `setLeftTool(...)`  |
| `private`    | `rightTool` | `String`         | `getRightTool()` | `setRightTool(...)` |

Weitere `public` Methoden: `walk()` und `executeAction(String action)`.

## Quellcode

- [`LegoFigure.java`](../../src/main/java/model/LegoFigure.java) — die gekapselte Modellklasse mit `private` Feldern, Gettern und Settern
