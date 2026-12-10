# Aufgabe 1 (18 Punkte)

- Ein Feld hat eine feste Länge, die bei der Erstellung festgelegt wird und danach nicht mehr verändert werden kann; es kann primitive Datentypen und Objekte speichern (1). Eine ArrayList wächst und schrumpft dynamisch, bietet Methoden wie **add**, **remove** und **size**, kann aber nur Objekte speichern (primitive Werte werden in Wrapper-Klassen verpackt) (1).

- Der Operator **==** vergleicht bei Referenzdatentypen die _Referenzen_, also ob beide Variablen auf dasselbe Objekt zeigen. Die Methode **equals(...)** vergleicht den _Inhalt_ der Zeichenketten. Zeichenketten müssen daher mit **equals(...)** verglichen werden (2).

- Statische Methoden gehören zur Klasse und können ohne Objekt über den Klassennamen aufgerufen werden; sie haben keinen Zugriff auf nichtstatische Attribute (kein **this**) (1). Nichtstatische Methoden gehören zu einem Objekt, benötigen eine Instanz und können auf deren Attribute zugreifen (1).

- Kapselung bedeutet, dass die Attribute einer Klasse als **private** vor direktem Zugriff von außen geschützt werden und der Zugriff nur über öffentliche Methoden (Getter, Setter) erfolgt (2). Vorteile (je 1): Die Werte können beim Setzen geprüft werden (Gültigkeit/Konsistenz der Daten bleibt gewährleistet); die interne Implementierung kann geändert werden, ohne dass der aufrufende Code angepasst werden muss; Attribute können schreibgeschützt werden (nur Getter).

- Ein mit **final** deklariertes Attribut kann nach der Initialisierung (Deklaration oder Konstruktor) nicht mehr verändert werden (2). **static final** wird für Konstanten verwendet: Der Wert gehört zur Klasse (nur einmal vorhanden), ist unveränderlich und wird über den Klassennamen angesprochen, zum Beispiel **MAX_PLAYERS** (2).

- Eine Variable eines primitiven Datentyps speichert den Wert selbst (1,5); Beispiele: **int**, **double**, **boolean**, **char** (0,5). Eine Variable eines Referenzdatentyps speichert nur eine Referenz (Speicheradresse) auf ein Objekt (1,5); Beispiele: **String**, **ArrayList**, Felder, selbst definierte Klassen (0,5). Bei der Zuweisung wird bei primitiven Datentypen der Wert kopiert, bei Referenzdatentypen nur die Referenz, sodass danach beide Variablen auf dasselbe Objekt zeigen (nicht bewertet, ergänzende Erläuterung); Referenzdatentypen können außerdem den Wert **null** annehmen.
