import java.util.*;
public class BakeryItems {
    private String itemName;
    private double itemPrice;
    private int itemQuantity;
    private ArrayList<BakeryItems> items = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    public BakeryItems() {
    }

    public BakeryItems(String iName, double iPrice, int iQuantity) {
        this.itemName = iName;
        this.itemPrice = iPrice;
        this.itemQuantity = iQuantity;
    }

    public BakeryItems(String itemName, double itemPrice) {
        this.itemName = itemName;
        this.itemPrice = itemPrice;
    }

    public String getItemName() {
        return itemName;
    }

    public double getItemPrice() {
        return itemPrice;
    }

    public int getItemQuantity() {
        return itemQuantity;
    }

    public void setItemQuantity(int iq){
        this.itemQuantity=iq;
    }

    public void addItem(BakeryItems item) {
        items.add(item);
    }

    public void addItem(String iName, double iPrice, int iQuantity) {
        items.add(new BakeryItems(iName, iPrice, iQuantity));
    }
    
    public int getTotalBakeryItems() {
        return itemQuantity;
    }
    public void displayItems() {
        System.out.println("Menu:");
        if (items.isEmpty()) {
            System.out.println("No items available.");
        } else {
            for (int i = 0; i < items.size(); i++) {
                BakeryItems item = items.get(i);
                System.out.println((i + 1) + ". " + item.getItemName() + " - RM" + item.getItemPrice() + " (Quantity: " + item.getItemQuantity() + ")");
            }
        }
    }

    public void deleteItem() {
        displayItems();
        System.out.println("Enter the item number to delete:");
        while (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter a valid item number:");
            sc.next(); // Clear invalid input
        }
        int itemNumber = sc.nextInt();
        if (itemNumber > 0 && itemNumber <= items.size()) {
            items.remove(itemNumber - 1);
            System.out.println("Item deleted successfully!");
        } else {
            System.out.println("Invalid item number.");
        }
    }

    public void editItem() {
        displayItems();
        System.out.println("Enter the item number to edit:");
        while (!sc.hasNextInt()) {
            System.out.println("Invalid input. Please enter a valid item number:");
            sc.next(); // Clear invalid input
        }
        int itemNumber = sc.nextInt();
        if (itemNumber > 0 && itemNumber <= items.size()) {
            BakeryItems item = items.get(itemNumber - 1);
            System.out.println("Enter new item name (or press Enter to keep current):");
            sc.nextLine(); // Consume newline
            String newName = sc.nextLine();
            if (!newName.isEmpty()) {
                item.itemName = newName;
            }
            System.out.println("Enter new item price (or -1 to keep current):");
            while (!sc.hasNextDouble()) {
                System.out.println("Invalid input. Please enter a valid price:");
                sc.next(); // Clear invalid input
            }
            double newPrice = sc.nextDouble();
            if (newPrice != -1) {
                item.itemPrice = newPrice;
            }
            System.out.println("Enter new item quantity (or -1 to keep current):");
            while (!sc.hasNextInt()) {
                System.out.println("Invalid input. Please enter a valid quantity:");
                sc.next(); // Clear invalid input
            }
            int newQuantity = sc.nextInt();
            if (newQuantity != -1) {
                item.itemQuantity = newQuantity;
            }
            System.out.println("Item edited successfully!");
        } else {
            System.out.println("Invalid item number.");
        }
    }

    public ArrayList<BakeryItems> getItems() {
        return items;
    }
}