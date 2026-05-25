import java.util.*;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BakeryItems bakeryItems = new BakeryItems();
        List<Order.OrderDetail> orders=new ArrayList<Order.OrderDetail>();
        Admin admin = new Admin(bakeryItems);
        Customer customer = new Customer(bakeryItems);

        boolean exit = false;
        do {
            System.out.println("admin or customer (or type 'exit' to quit):");
            String user = sc.next();

            if (user.equalsIgnoreCase("customer")) {
                orders=customer.cusChoice().getOrders();
            } else if (user.equalsIgnoreCase("admin")) {
                admin.adLoggedIn(orders, bakeryItems);
            } else if (user.equalsIgnoreCase("exit")) {
                exit = true;
                System.out.println("Exiting the system. Goodbye!");
            } else {
                System.out.println("Invalid input. Please enter 'admin' or 'customer'.");
            }
        } while (!exit);
    }
}


/*REFERENCE
author:mexslacker & enesgonez
date:oct21,2022
title:I wanted to make a register and login system in console in java
codeversion:N/A
url:https://stackoverflow.com/questions/74154921/i-wanted-to-make-a-register-and-login-system-in-console-in-java
 
 
Title: ArrayList in Java
Author: GeeksforGeeks
Date: Accessed July 25, 2024
Code version: N/A
Availability: https://www.geeksforgeeks.org/arraylist-in-java/

Title: Calendar Class in Java with Examples
Author: GeeksforGeeks
Date: Accessed July 25, 2024
Code version: N/A
Availability: https://www.geeksforgeeks.org/calendar-class-in-java-with-examples/ 
*/
