import java.util.ArrayList;

public class OrderHistory {
    private ArrayList<String> orderHistory = new ArrayList<>();

    public OrderHistory(){
        
    }
    public void addOrder(String itemName) {
        orderHistory.add(itemName);
    }

    public void viewOrderHistory() {
        if (orderHistory.isEmpty()) {
            System.out.println("No orders have been made.");
        } else {
            System.out.println("Order History:");
            for (String order : orderHistory) {
                System.out.println(order);
            }
        }
    }
}

