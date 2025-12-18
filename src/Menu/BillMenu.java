package Menu;

import Repository.InventoryRepo;
import Repository.CartRepo;

public class BillMenu extends MenuController{

    InventoryRepo inventory;
    CartRepo cart;

    public BillMenu(InventoryRepo inventory, CartRepo cart) {
        super("Bill");
        this.inventory = inventory;
        this.cart = cart;
    }

    public void operations() {
        cart.bill(inventory);
    }
}
