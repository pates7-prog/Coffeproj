// CustomDrink.java
public class CustomDrink implements Beverage {

    private String name;
    private String type;
    private String size;
    private String milk;
    private int shots;
    private String sweetener;
    private double cost;

    public CustomDrink(String name, String type, String size,
                       String milk, int shots, String sweetener) {

        this.name = name;
        this.type = type;
        this.size = size;
        this.milk = milk;
        this.shots = shots;
        this.sweetener = sweetener;

        cost = 3.00 + (shots * 0.50);
    }

    public String getDescription() {
        return name + " (" + type + "), Size: " + size +
                ", Milk: " + milk +
                ", Shots: " + shots +
                ", Sweetener: " + sweetener;
    }

    public double getCost() {
        return cost;
    }
}