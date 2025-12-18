package Repository;

import Model.Item;
import java.util.HashMap;

public class CartRepo {
    // Key = item name, Value = quantity
    private HashMap<String, Double> cart = new HashMap<>();

    // add to cart
    public void addToCart(Item item, double qty) {
        cart.put(item.name, qty);
    }

    // display cart
    public void displaycart(InventoryRepo inventory) {
        System.out.println("-----------CART-----------");
        for (String name : cart.keySet()) {
            Item item = inventory.getItem(name);
            System.out.println(name + "Qty: " + cart.get(name) + " Price: " + item.price);
        }
    }
    // bill and reduce inventory

    public void bill(InventoryRepo inventory) {
        double total = 0;
        System.out.println("--------------BILL------------");
        for (String name : cart.keySet()) {
            Item item = inventory.getItem(name);
            double qty = cart.get(name);
            double cost = item.price * qty;
            total += cost;
            item.qty -= qty;
            System.out.println(name + " Rs:" + cost);
        }
        System.out.println("Total:" + total);
        cart.clear();
    }
}
