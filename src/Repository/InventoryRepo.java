package Repository;

import Model.Item;
import java.util.HashMap;

public class InventoryRepo {
    private HashMap<String, Item> inventory = new HashMap<>(); // key=item name, value= Item object

    // add new item
    public void addItem(Item item) {
        inventory.put(item.name.toLowerCase(), item);
    }

    // get item by name
    public Item getItem(String name) {
        return inventory.get(name.toLowerCase());
    }

    // display Inventory
    public void displayItem() {
        for (Item i : inventory.values()) {
            System.out.println(
                    i.name + " " + "price:" + i.price + " " + (i.isWeigthed ? "per kg" : "per Item") + " " + i.qty);
        }
    }
}
