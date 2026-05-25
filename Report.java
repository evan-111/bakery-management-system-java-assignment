import java.util.*;
public class Report {
    private int totalNumCustomerOrderDay;
    private double totalSalesDay;
    private int totalBakeryItems;

    private List<Order.OrderDetail> orders;
    private BakeryItems bakeryItems;

    public Report(){

    }
    public Report(List<Order.OrderDetail> orders, BakeryItems bakeryItems) {
        this.orders = orders;
        this.bakeryItems = bakeryItems;
        calculateReport(orders,bakeryItems);
    }

    private void calculateReport(List<Order.OrderDetail> orders, BakeryItems bakeryItems) {
        totalNumCustomerOrderDay = 0;
        totalSalesDay = 0.0;
        totalBakeryItems = 0;
    
        
        for (BakeryItems item : bakeryItems.getItems()) {
            totalBakeryItems += item.getItemQuantity();
        }
    
        for (Order.OrderDetail order : orders) {
            if (isToday(order.getOrderDate())) {
                totalNumCustomerOrderDay++;
                totalSalesDay += order.getTotalPrice();
            }
        }
    }

    private boolean isToday(Date orderDate) {
        Calendar calendar = Calendar.getInstance();
        Calendar orderCalendar = Calendar.getInstance();
        orderCalendar.setTime(orderDate);

        return calendar.get(Calendar.YEAR) == orderCalendar.get(Calendar.YEAR) &&
                calendar.get(Calendar.DAY_OF_YEAR) == orderCalendar.get(Calendar.DAY_OF_YEAR);
    }

    public void displayReport() {
        System.out.println("Sales Report:");
        System.out.println("Total Bakery Items: " + totalBakeryItems);
        System.out.println("Total Orders Today: " + totalNumCustomerOrderDay);
        System.out.println("Total Sales Today: RM" + totalSalesDay);
    }
}
