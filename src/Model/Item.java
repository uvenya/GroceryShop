package Model;

public class Item {
    public String name;
    public double price;
    public boolean isWeigthed;
    public double qty;

    // constructor
    public Item(String name, double price, boolean isWeigthed, double qty) {
        this.name = name;
        this.price = price;
        this.isWeigthed = isWeigthed;
        this.qty = qty;
    }

}
