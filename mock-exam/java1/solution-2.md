# Aufgabe 2 (22 Punkte)

## Klasse _WindDice_

```java
public class WindDice { // 0,5

    public Wind rollTheDice() { // 0,5
        Random random = new Random(); // 0,5
        int randomNumber = random.nextInt(6); // 0,5
        return switch (randomNumber) { // 0,5
            case 0 -> Wind.TAILWIND; // 0,5
            case 1, 2, 3 -> Wind.CALM; // 1
            default -> Wind.HEADWIND; // 0,5
        };
    } // 4

} // 4,5
```

## Klasse _MainClass_

```java
public class MainClass { // 0,5

    public static void main(String[] args) { // 0,5
        Scanner scanner = new Scanner(System.in); // 1
        WindDice windDice = new WindDice(); // 0,5
        Random random = new Random(); // 0,5

        System.out.print("Wie viele Skispringer nehmen teil?: "); // 0,5
        int count = scanner.nextInt(); // 1

        List<SkiJumper> jumpers = new ArrayList<>(); // 0,5
        for (int i = 0; i < count; i++) { // 1
            System.out.print("Name des Skispringers: "); // 0,5
            String name = scanner.next(); // 0,5
            SkiJumper jumper = new SkiJumper(name); // 1
            jumpers.add(jumper); // 0,5
        }
        System.out.println();

        for (int round = 1; round <= 3; round++) { // 1
            System.out.println("Runde " + round + ":"); // 0,5
            for (SkiJumper jumper : jumpers) { // 1
                Wind wind = windDice.rollTheDice(); // 0,5
                int distance = random.nextInt(80, 121); // 0,5
                int bonus = wind.getDistanceBonusInMeters(); // 0,5
                jumper.addDistance(distance + bonus); // 0,5
                System.out.println(jumper.getName() + ": Gesamtweite "
                        + jumper.getTotalDistanceInMeters() + "m (Weite "
                        + distance + "m, Bonus " + bonus + "m, "
                        + wind.getDescription() + ")"); // 1
            }
            System.out.println();
        }

        SkiJumper winner = jumpers.get(0); // 0,5
        for (SkiJumper jumper : jumpers) { // 1
            if (jumper.getTotalDistanceInMeters()
                    > winner.getTotalDistanceInMeters()) { // 1
                winner = jumper; // 0,5
            }
        }
        System.out.println(winner.getName() + " gewinnt!"); // 0,5
    } // 17

} // 17,5
```
