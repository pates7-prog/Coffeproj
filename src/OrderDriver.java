// OrderDriver.java
public class OrderDriver {

    public static void main(String[] args) {

        Beverage latte = new CustomBeverageBuilder("Latte")
                .setType("Hot")
                .setSize("Large")
                .setMilk("Oat")
                .setShots(2)
                .setSweetener("Honey")
                .build();

        Beverage tea = new CustomBeverageBuilder("Tea")
                .setType("Iced")
                .setSize("Medium")
                .setMilk("None")
                .setShots(0)
                .setSweetener("Stevia")
                .build();

        Order order = new Order("Takeout");

        order.addDrink(latte);
        order.addDrink(tea);

        order.printOrder();
    }
}