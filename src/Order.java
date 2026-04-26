// Order.java
import java.util.ArrayList;

public class Order {

    private String orderType;
    private ArrayList<Beverage> drinks = new ArrayList<>();

    public Order(String orderType) {
        this.orderType = orderType;
    }

    public void addDrink(Beverage drink) {
        drinks.add(drink);
    }

    public void printOrder() {
        System.out.println("Order Type: " + orderType);
        System.out.println("----------------------");

        for (Beverage drink : drinks) {
            System.out.println(drink.getDescription() +
                    " - $" + drink.getCost());
        }
    }
}