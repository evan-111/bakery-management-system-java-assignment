import java.util.Scanner;
public class Customer extends User {
    private Scanner sc = new Scanner(System.in);
    private String cusEmail;
    BakeryItems bakeryItems;
    OrderHistory orderHistory = new OrderHistory(); // Initialize OrderHistory
    
    public Customer(){

    }
    public Customer(BakeryItems bakeryItems){
        this.bakeryItems=bakeryItems;
    }

    public Customer(String cusEmail, String password, BakeryItems bakeryItems) {
        super.password=password;
        this.cusEmail = cusEmail;
        this.bakeryItems = bakeryItems;
        User.addUser(this); 
    }

    public String getEmail() {
        return cusEmail;
    }

    public String getUsername() {
        return cusEmail;
    }

   
    public void Cusregister() {
        System.out.println("Enter an email for registration:");
        String email = sc.next();
        System.out.println("Enter a password:");
        String password = sc.next();

        // Check if the email already exists
        if (User.findUserByEmail(email) != null) {
            System.out.println("Email already exists. Please choose a different email.");
        } else {
            new Customer(email, password, bakeryItems); // Create a new Customer and add to list
            System.out.println("Registration successful!");
        }
    }

    // Method to log in
    public Customer Cuslogin() {
        System.out.println("Enter your email:");
        String email = sc.next();
        System.out.println("Enter your password:");
        String password = sc.next();

        User user = User.findUserByEmail(email);
        if (user != null && user.getPassword().equals(password)) {
            System.out.println("Login successful!");
            return (Customer) user; // Return the logged-in customer
        } else {
            System.out.println("Invalid credentials. Login failed.");
            return null;
        }
    }

    public Order cusChoice() {
        int option;
        boolean loginSuccessful = false;
        Customer customer = null;
        Order newOrd = new Order();

        do {
            System.out.println("1: Register\n2: Login\n3: Exit\nPlease choose an option(1,2,3)");
            option = sc.nextInt();

            if (option == 1) {
                Cusregister();
            } else if (option == 2) {
                customer = Cuslogin();
                if (customer != null) {
                    loginSuccessful = true;
                    newOrd = loggedInMenu();
                }
            } else if (option == 3) {
                System.out.println("Exiting customer menu.");
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        } while (option != 3 && !loginSuccessful);
        return newOrd;
    }

    private Order loggedInMenu() {
        int option;
        Menu menu = new Menu(bakeryItems); // Pass bakeryItems to Menu
        
        Order order = new Order(bakeryItems, orderHistory); // Pass both BakeryItems and OrderHistory

        do {
            System.out.println("1: View Menu\n2: Make payment\n3: View Order History\n4: Logout\nPlease choose an option(1,2,3,4)");
            option = sc.nextInt();

            if (option == 1) {
                menu.customerMenu();
                order.orderItem();
            }else if(option==2){
                order.processPayment();
            } else if (option == 3) {
                orderHistory.viewOrderHistory();
            } else if (option == 4) {
                System.out.println("Logging out...");
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        } while (option != 4);
        return order;
    }

   
}
