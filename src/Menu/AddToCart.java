package Menu;
import Repository.InventoryRepo;
import Repository.CartRepo;
import Model.Item;
import java.util.Scanner;

public class AddToCart extends MenuController{
    
    InventoryRepo inventory;
    CartRepo cart;

    Scanner sc = new Scanner(System.in);
    
    public AddToCart(InventoryRepo inventory, CartRepo cart){
        super("Add to Cart");
        this.inventory=inventory;
        this.cart=cart;
    }

    public void operations(){
        System.out.println("Item name: ");
        String name=sc.nextLine();

        Item item=inventory.getItem(name);
        if(item==null){
            System.out.println("Item not found");
            return;
        }

        System.out.println("Enter Quantity: ");
        double qty=sc.nextDouble();
        sc.nextLine();

        if(qty > item.qty){
            System.out.println("Not enough Stock!");
            return;
        }
        cart.addToCart(item, qty);
        System.out.println("Added to Cart");
    }


}
