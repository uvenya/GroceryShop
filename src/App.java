import Menu.*;
import Repository.*;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {
        InventoryRepo inventory = new InventoryRepo();
        CartRepo cart = new CartRepo();

        MenuController[] menus = {
                new AddItem(inventory), new DisplayMenu(inventory), new AddToCart(inventory, cart),
                new ViewCart(inventory, cart), new BillMenu(inventory, cart)
        };

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("----------Grocery Shop------------");
            for (int i = 0; i < menus.length; i++) {
                System.out.println(i + "-" + menus[i].menuName);
            }

            System.out.println("Choose Option: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice >= 0 && choice < menus.length) {
                menus[choice].operations();
            } else {
                System.out.println("Invalid choice");
            }
        }
    }
}
