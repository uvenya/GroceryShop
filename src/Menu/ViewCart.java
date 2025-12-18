package Menu;

import Repository.InventoryRepo;
import Repository.CartRepo;

public class ViewCart extends MenuController{

    InventoryRepo inventory;
    CartRepo cart;

    public ViewCart(InventoryRepo inventory, CartRepo cart) {
        super("View Cart");
        this.inventory = inventory;
        this.cart = cart;
    }

    public void operations() {
        cart.displaycart(inventory);
    }
}
