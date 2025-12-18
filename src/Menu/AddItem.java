package Menu;

import Model.Item;
import Repository.InventoryRepo;
import java.util.Scanner;

public class AddItem extends MenuController {
    InventoryRepo inventory;
    Scanner sc = new Scanner(System.in);

    // add item to inventory by shopkeeper
    public AddItem(InventoryRepo inventory) {
        super("Add Item");
        this.inventory = inventory;
    }

    public void operations() {
        System.out.println("Item name: ");
        String name = sc.nextLine();
        System.out.println("Price: ");
        double price = sc.nextDouble();
        System.out.println("Is weighted: ");
        boolean isWeigthed = sc.nextBoolean();
        System.out.println("Quantity: ");
        Double qty = sc.nextDouble();
        sc.nextLine();

        inventory.addItem(new Item(name, price, isWeigthed, qty));
        System.out.println("Item added");
    }

}
