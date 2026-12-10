# Aufgabe 4 (31 Punkte)

Erstelle die Klasse **CraftStall** (5,5 Punkte), die Klasse **ChristmasMarket** (12,5 Punkte) und die Klasse **StallReader** (13 Punkte) anhand des abgebildeten Klassendiagramms. Die Klassen **AbstractStall** und **FoodStall** sind bereits vollständig implementiert und müssen nicht erstellt werden.

## Hinweis zur Klasse _CraftStall_

Die Methode **double getRevenueInEuro()** soll den Umsatz des Stands zurückgeben (verkaufte Stückzahl multipliziert mit dem Preis pro Stück).

## Hinweise zur Klasse _ChristmasMarket_

- Die Methode **int getTotalPortionsSold()** soll die Summe der verkauften Portionen aller Essensstände des Marktes zurückgeben (4,5 Punkte)
- Die Methode **AbstractStall getTopStall()** soll den Stand mit dem größten Umsatz zurückgeben; hat der Markt keine Stände, soll **null** zurückgegeben werden; bei gleichem Umsatz gewinnt der Stand, der in der Liste zuerst kommt (5 Punkte)

## Hinweise zur Klasse _StallReader_

- Die statische Methode **List<AbstractStall> readStalls(file: File)** soll alle Stände der eingehenden Datei zurückgeben (12,5 Punkte)

## Beispielhafter Aufbau der Standdatei

```
Glühwein;1;F;120;3.50
Kerzenwerkstatt;2;C;30;12.90
Bratwurst;3;F;200;4.00
Holzspielzeug;4;C;18;24.50
```

Jede Zeile enthält **Name**, **Standnummer**, **Typ** (**F** für Essensstand, **C** für Kunsthandwerksstand), **verkaufte Menge** (Portionen bzw. Stücke) und **Preis in Euro** (pro Portion bzw. pro Stück), getrennt durch Semikolons.

## Klassendiagramm

```mermaid
classDiagram
    ChristmasMarket o-- AbstractStall
    AbstractStall <|-- FoodStall : extends
    AbstractStall <|-- CraftStall : extends

    class ChristmasMarket {
        -name: String #123;final#125;
        -stalls: List~AbstractStall~ #123;final#125;
        +ChristmasMarket(name: String, stalls: List~AbstractStall~)
        +getTotalPortionsSold() int
        +getTopStall() AbstractStall
    }

    class AbstractStall {
        <<abstract>>
        -name: String #123;final#125;
        -boothNumber: int #123;final#125;
        +AbstractStall(name: String, boothNumber: int)
        +getName() String
        +getBoothNumber() int
        +getRevenueInEuro() double*
    }

    class FoodStall {
        -portionsSold: int #123;final#125;
        -pricePerPortionInEuro: double #123;final#125;
        +FoodStall(name: String, boothNumber: int, portionsSold: int, pricePerPortionInEuro: double)
        +getPortionsSold() int
        +getPricePerPortionInEuro() double
        +getRevenueInEuro() double
    }

    class CraftStall {
        -itemsSold: int #123;final#125;
        -pricePerItemInEuro: double #123;final#125;
        +CraftStall(name: String, boothNumber: int, itemsSold: int, pricePerItemInEuro: double)
        +getRevenueInEuro() double
    }

    class StallReader {
        +readStalls(file: File) List~AbstractStall~$
    }

    style ChristmasMarket fill:#fff,stroke:#000
    style CraftStall fill:#fff,stroke:#000
    style StallReader fill:#fff,stroke:#000
```
