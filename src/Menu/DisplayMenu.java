package Menu;

import Repository.InventoryRepo;

public class DisplayMenu extends MenuController {
    InventoryRepo inventory;

    public DisplayMenu(InventoryRepo inventory) {
        super("Display Inventory");
        this.inventory = inventory;
    }

    public void operations() {
        inventory.displayItem();
    }
}
