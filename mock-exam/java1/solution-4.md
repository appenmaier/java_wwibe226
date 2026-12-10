# Aufgabe 4 (32 Punkte)

## Klasse _CraftStall_

```java
public class CraftStall extends AbstractStall { // 1

    private final int itemsSold; // 0,5
    private final double pricePerItemInEuro; // 0,5

    public CraftStall(String name, int boothNumber, int itemsSold,
            double pricePerItemInEuro) { // 0,5
        super(name, boothNumber); // 1
        this.itemsSold = itemsSold; // 0,5
        this.pricePerItemInEuro = pricePerItemInEuro; // 0,5
    } // 2,5

    @Override
    public double getRevenueInEuro() { // 0,5
        return itemsSold * pricePerItemInEuro; // 1
    } // 1,5

} // 6
```

## Klasse _ChristmasMarket_

```java
public class ChristmasMarket { // 0,5

    private final String name; // 0,5
    private final List<AbstractStall> stalls; // 0,5

    public ChristmasMarket(String name, List<AbstractStall> stalls) { // 0,5
        this.name = name; // 0,5
        this.stalls = stalls; // 0,5
    } // 1,5

    public double getTotalRevenueInEuro() { // 0,5
        double total = 0; // 0,5
        for (AbstractStall stall : stalls) { // 1
            total += stall.getRevenueInEuro(); // 1
        }
        return total; // 0,5
    } // 3,5

    public AbstractStall getTopStall() { // 0,5
        if (stalls.size() == 0) { // 1
            return null; // 0,5
        }
        AbstractStall top = stalls.get(0); // 0,5
        for (AbstractStall stall : stalls) { // 0,5
            if (stall.getRevenueInEuro() > top.getRevenueInEuro()) { // 0,5
                top = stall; // 0,5
            }
        }
        return top; // 0,5
    } // 4

} // 10,5
```

## Klasse _StallReader_

```java
public class StallReader { // 0,5

    public static List<AbstractStall> readStalls(File file)
            throws FileNotFoundException { // 0,5
        List<AbstractStall> stalls = new ArrayList<>(); // 0,5
        Scanner scanner = new Scanner(file); // 0,5
        while (scanner.hasNextLine()) { // 1
            String line = scanner.nextLine(); // 0,5
            if (line.length() == 0 || line.charAt(0) == '#') { // 1,5
                continue; // 0,5
            }
            String[] tokens = line.split(";"); // 1
            String name = tokens[0]; // 0,5
            int boothNumber = Integer.parseInt(tokens[1]); // 1
            String type = tokens[2]; // 0,5
            int sold = Integer.parseInt(tokens[3]); // 1
            double price = Double.parseDouble(tokens[4]); // 1
            if (type.equals("F")) { // 1
                stalls.add(new FoodStall(name, boothNumber, sold, price)); // 1
            } else if (type.equals("C")) { // 1
                stalls.add(new CraftStall(name, boothNumber, sold, price)); // 1
            }
        }
        scanner.close(); // 0,5
        return stalls; // 0,5
    } // 15

} // 15,5
```
