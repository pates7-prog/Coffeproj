// CustomBeverageBuilder.java
public class CustomBeverageBuilder implements BeverageBuilder {

    private String name;
    private String type;
    private String size;
    private String milk;
    private int shots;
    private String sweetener;

    public CustomBeverageBuilder(String name) {
        this.name = name;
    }

    public BeverageBuilder setType(String type) {
        this.type = type;
        return this;
    }

    public BeverageBuilder setSize(String size) {
        this.size = size;
        return this;
    }

    public BeverageBuilder setMilk(String milk) {
        this.milk = milk;
        return this;
    }

    public BeverageBuilder setShots(int shots) {
        this.shots = shots;
        return this;
    }

    public BeverageBuilder setSweetener(String sweetener) {
        this.sweetener = sweetener;
        return this;
    }

    public Beverage build() {
        return new CustomDrink(name, type, size, milk, shots, sweetener);
    }
}