# LEGO-Figuren-Wiederholung 3: Viele Figuren aus einer Datei

| Schritt                               | Neues Konzept                                                                                            |
| ------------------------------------- | -------------------------------------------------------------------------------------------------------- |
| [Wiederholung 1](lego-repetition1.md) | Objekte erzeugen, Methoden aufrufen                                                                      |
| [Wiederholung 2](lego-repetition2.md) | Umstieg auf Datenkapselung: `private` Felder mit Gettern und Settern                                     |
| **Wiederholung 3**                    | **Java API: Aufzählungen (Enums), `ArrayList`, Wrapper-Klassen, Einlesen aus einer Datei mit `Scanner`** |
| [Wiederholung 4](lego-repetition4.md) | Vererbung, Up-/Downcast, dynamische Polymorphie                                                          |
| [Wiederholung 5](lego-repetition5.md) | Schnittstellen (Interfaces): die `kann-etwas`-Beziehung                                                  |

In der dritten Wiederholung (Thema: Java API) bleibt die Modellklasse
`LegoFigure` in ihrem Aufbau unverändert. Neu ist zunächst, dass die bisher als
`String` (Kopf, Torso) bzw. als einfache Klasse (Beine) modellierten Bausteine
durch **Aufzählungen (Enums)** `LegoFigureHead`, `LegoFigureTorso` und
`LegoFigureLegs` ersetzt werden. Beliebige Texte sind damit nicht mehr möglich,
es gibt nur noch feste Werte. Außerdem geht es
um den Umgang mit _vielen_ Figuren: Diese werden nicht mehr einzeln im Code
erzeugt, sondern zeilenweise aus der Datei `legofigures.txt` eingelesen und in
einer `ArrayList<LegoFigure>` gesammelt.

Jede Zeile hat das Format `HEAD;TORSO;LEGS;COUNT`, zum Beispiel:

```
DEFAULT;ASTRONAUT;DEFAULT;2
PIRATE;PIRATE;PIRATE;1
```

## Zentrale Lernziele

- Aufzählungen (Enums) als Typen mit festen Werten verstehen
  (`LegoFigureTorso.KNIGHT`).
- Eine Datei mit `Scanner` zeilenweise lesen.
- Eine Zeile mit `split(";")` in ihre Bestandteile zerlegen.
- Aus einem String mit `Enum.valueOf(...)` den passenden Enum-Wert gewinnen.
- Mehrere Objekte in einer `ArrayList` verwalten und mit einer Schleife
  durchlaufen.

## Aufbau

Die Modellklasse `LegoFigure` entspricht dem Stand von Wiederholung 2
(gekapselt, mit Gettern und Settern). Neu sind die Demo-Klasse und die drei
Aufzählungen.

**Demo-Klasse `D29_Repetition3`**

| Methode                      | Bedeutung                                                            |
| ---------------------------- | -------------------------------------------------------------------- |
| `main(String[] args)`        | liest die Figuren ein und gibt sie aus                               |
| `readLegoFigures(File file)` | liest die Datei zeilenweise und liefert eine `ArrayList<LegoFigure>` |

**Aufzählungen**

| Aufzählung        | Werte                                     |
| ----------------- | ----------------------------------------- |
| `LegoFigureHead`  | `DEFAULT`, `PIRATE`                       |
| `LegoFigureTorso` | `ASTRONAUT`, `KNIGHT`, `PIRATE`, `OUTLAW` |
| `LegoFigureLegs`  | `DEFAULT`, `PIRATE`                       |

`LegoFigure` verwendet diese Aufzählungen statt `String` bzw. der Klasse
`LegoFigureLegs` als Typen für `head`, `torso` und `legs`; `D29_Repetition3` erzeugt die Figuren und hält sie in einer
`ArrayList<LegoFigure>`.

## Quellcode

- [`D29_Repetition3.java`](../../src/main/java/main/D29_Repetition3.java) — die Demo mit `readLegoFigures(...)`
- [`LegoFigure.java`](../../src/main/java/model/LegoFigure.java) — die Modellklasse
- [`LegoFigureHead.java`](../../src/main/java/model/LegoFigureHead.java) — Enum: Kopf
- [`LegoFigureTorso.java`](../../src/main/java/model/LegoFigureTorso.java) — Enum: Torso
- [`LegoFigureLegs.java`](../../src/main/java/model/LegoFigureLegs.java) — Enum: Beine
- [`legofigures.txt`](../../src/main/resources/legofigures.txt) — die eingelesene Datendatei
