import java.util.*;
public class Menu {
    private BakeryItems bakeryItems;

    public Menu(){
        
    }
    public Menu(BakeryItems bakeryItems) {
        this.bakeryItems = bakeryItems;
    }

    public void customerMenu() {
        System.out.println("Customer Menu:");
        ArrayList<BakeryItems> items = bakeryItems.getItems();
        if (items.isEmpty()) {
            System.out.println("No items available.");
        } else {
            for (int i = 0; i < items.size(); i++) {
                BakeryItems item = items.get(i);
                System.out.println("-" + item.getItemName() + " - RM" + item.getItemPrice());
            }
        }
    }

    public void adminMenu() {
        System.out.println("Admin Menu:");
        ArrayList<BakeryItems> items = bakeryItems.getItems();
        if (items.isEmpty()) {
            System.out.println("No items available.");
        } else {
            for (int i = 0; i < items.size(); i++) {
                BakeryItems item = items.get(i);
                System.out.println((i + 1) + ". " + item.getItemName() + " - RM" + item.getItemPrice() + " (Quantity: " + item.getItemQuantity() + ")");
            }
        }
    }
}