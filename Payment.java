import java.util.Scanner;

public class Payment {
    private double totalPrice; 
    private double amountPaid; 
    private double change;     
    private boolean paymentSuccessful;
    private Scanner sc = new Scanner(System.in);

    public Payment(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    public void processPayment() {
        System.out.printf("Total Price: RM%.2f\n", totalPrice);
        System.out.print("Enter amount paid: RM");

        while (!sc.hasNextDouble()) {
            System.out.println("Invalid input. Please enter a valid amount:");
            sc.next(); 
        }
        amountPaid = sc.nextDouble();

        if (amountPaid >= totalPrice) {
            change = amountPaid - totalPrice;
            System.out.printf("Payment successful! Change to be returned: RM%.2f\n", change);
            paymentSuccessful = true;
        } else {
            System.out.printf("Insufficient payment. You need to pay RM%.2f more.\n", totalPrice - amountPaid);
            paymentSuccessful = false;
        }
    }

    public boolean isPaymentSuccessful() {
        return paymentSuccessful;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public double getChange() {
        return change;
    }

    public double getAmountPaid() {
        return amountPaid;
    }
}

