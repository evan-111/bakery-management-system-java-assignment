import java.util.*;
public class Order {
    private BakeryItems bakeryItems;
    private OrderHistory orderHistory;
    private List<BakeryItems> orderedItems = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);
    private List<OrderDetail> orders = new ArrayList<>(); 

    public Order(){}
    public Order(BakeryItems bakeryItems, OrderHistory orderHistory) {
        this.bakeryItems = bakeryItems;
        this.orderHistory = orderHistory;
    }

    public void orderItem() {
        int option;
        do {
            System.out.println("1: Make order\n2: Quit\nPlease choose an option(1,2)");
            option = sc.nextInt();
            if (option == 1) {
                System.out.println("Make order");
                makeOrder();
            } else if (option == 2) {
                System.out.println("Quitting...");
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        } while (option != 2);
    }

    public void makeOrder() {
        if (bakeryItems == null) {
            System.out.println("BakeryItems is not initialized!");
            return;
        }
        bakeryItems.displayItems();
        System.out.println("Enter the name of the item you want to order:");
        sc.nextLine(); // Consume newline
        String itemName = sc.nextLine();
        BakeryItems item = bakeryItems.getItems().stream()
                .filter(b -> b.getItemName().equalsIgnoreCase(itemName))
                .findFirst()
                .orElse(null);
    
        if (item != null && item.getItemQuantity() > 0) {
            // Add item to the order
            orderedItems.add(item);
            orderHistory.addOrder(itemName);
            // Decrement the item quantity
            int itemQuantity = item.getItemQuantity();
            itemQuantity--;
            item.setItemQuantity(itemQuantity);
            System.out.println("Item added to order!");
        } else if (item != null && item.getItemQuantity() <= 0) {
            System.out.println("Item out of stock. Please choose another item.");
        } else {
            System.out.println("Item not found. Please try again.");
        }
    }
    

    public void processPayment() {
        if (orderedItems.isEmpty()) {
            System.out.println("No items ordered yet.");
            return;
        }

        double totalPrice = orderedItems.stream()
                .mapToDouble(BakeryItems::getItemPrice)
                .sum();

        Payment payment = new Payment(totalPrice);
        payment.processPayment();
        if (payment.isPaymentSuccessful()) {
            orders.add(new OrderDetail(new Date(), totalPrice)); 
            System.out.println("Payment successful! Order has been processed.");
        } else {
            System.out.println("Payment failed. Please try again.");
        }
        orderedItems.clear(); 
    }

    public List<OrderDetail> getOrders() {
        return orders; 
    }

    public static class OrderDetail { 
        private Date orderDate;
        private double totalPrice;

        public OrderDetail(Date orderDate, double totalPrice) {
            this.orderDate = orderDate;
            this.totalPrice = totalPrice;
        }

        public Date getOrderDate() {
            return orderDate;
        }

        public double getTotalPrice() {
            return totalPrice;
        }
    }
}
