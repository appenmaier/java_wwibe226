# LEGO-Figuren-Wiederholung 1: Objekte und Methoden

Dies ist der erste von mehreren aufeinander aufbauenden Schritten durch die
LEGO-Figuren. Jede Wiederholung fügt ein neues Konzept hinzu.

| Schritt                               | Neues Konzept                                                                                        |
| ------------------------------------- | ---------------------------------------------------------------------------------------------------- |
| **Wiederholung 1**                    | **Objekte erzeugen, Methoden aufrufen**                                                              |
| [Wiederholung 2](lego-repetition2.md) | Umstieg auf Datenkapselung: `private` Felder mit Gettern und Settern                                 |
| [Wiederholung 3](lego-repetition3.md) | Java API: Aufzählungen (Enums), `ArrayList`, Wrapper-Klassen, Einlesen aus einer Datei mit `Scanner` |
| [Wiederholung 4](lego-repetition4.md) | Vererbung, Up-/Downcast, dynamische Polymorphie                                                      |
| [Wiederholung 5](lego-repetition5.md) | Schnittstellen (Interfaces): die `kann-etwas`-Beziehung                                              |

In der ersten Wiederholung gibt es eine einzige Modellklasse `LegoFigure`. Eine
Figur setzt sich aus drei festen Bausteinen zusammen — Kopf, Torso und Beine —,
die beim Erzeugen übergeben werden. Kopf und Torso werden dabei einfach als
`String` beschrieben (z. B. `"Default"`, `"Yellow Space Marine"`), die Beine als
Objekt der einfachen Klasse `LegoFigureLegs` mit einem linken und einem rechten
Bein. Kopfbedeckung und Werkzeuge lassen sich nachträglich setzen.

## Zentrale Lernziele

- Ein Objekt mit dem Konstruktor erzeugen (`new LegoFigure(...)`).
- Ein Objekt als Argument eines anderen Objekts übergeben (`LegoFigureLegs` im
  Konstruktor von `LegoFigure`).
- Methoden auf einem Objekt aufrufen (`walk()`, `executeAction(...)`).
- Beobachten, dass bei zwei Setter-Aufrufen der letzte gewinnt
  (`setRightTool("Axe")` wird von `setRightTool("Sword")` überschrieben).

## Aufbau der Klasse `LegoFigure`

**Attribute**

| Attribut    | Typ              | Bemerkung                             |
| ----------- | ---------------- | ------------------------------------- |
| `head`      | `String`         | `final`, wird im Konstruktor gesetzt  |
| `torso`     | `String`         | `final`, wird im Konstruktor gesetzt  |
| `legs`      | `LegoFigureLegs` | `final`, wird im Konstruktor gesetzt  |
| `headGear`  | `String`         | Kopfbedeckung, nachträglich setzbar   |
| `leftTool`  | `String`         | Werkzeug links, nachträglich setzbar  |
| `rightTool` | `String`         | Werkzeug rechts, nachträglich setzbar |

Die Beine sind eine eigene, einfache Klasse `LegoFigureLegs`:

| Attribut   | Typ      | Bemerkung                            |
| ---------- | -------- | ------------------------------------ |
| `leftLeg`  | `String` | `final`, wird im Konstruktor gesetzt |
| `rightLeg` | `String` | `final`, wird im Konstruktor gesetzt |

**Methoden von `LegoFigure`**

| Methode                          | Rückgabe | Bedeutung                              |
| -------------------------------- | -------- | -------------------------------------- |
| `setHeadGear(String headGear)`   | `void`   | setzt die Kopfbedeckung                |
| `setLeftTool(String leftTool)`   | `void`   | setzt das Werkzeug in der linken Hand  |
| `setRightTool(String rightTool)` | `void`   | setzt das Werkzeug in der rechten Hand |
| `walk()`                         | `void`   | die Figur läuft                        |
| `executeAction(String action)`   | `void`   | die Figur führt die Aktion aus         |

## Quellcode

- [`D19_Repetition1.java`](../../src/main/java/main/D19_Repetition1.java) — die Demo
- [`LegoFigure.java`](../../src/main/java/model/LegoFigure.java) — die Modellklasse

Hinweis: Der Quellcode im Repository zeigt bereits den Stand nach
[Wiederholung 3](lego-repetition3.md), in dem Kopf, Torso und Beine durch
Aufzählungen (Enums) ersetzt wurden.
