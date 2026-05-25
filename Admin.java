import java.util.*;
public class Admin extends User {
    private String adminEmail;
    private Scanner sc = new Scanner(System.in);

    public Admin(BakeryItems bakeryItems) {
        this.bakeryItems=bakeryItems; 
        setAdmin();
    }

    public void setAdmin() {
        adminEmail = "adminemail";
        super.password = "adminpassword";
    }

    public Admin(String aEmail, String password, BakeryItems bakeryItems) {
        super.password=password; 
        this.adminEmail = aEmail;
        this.bakeryItems=bakeryItems;
    }

    public String getAdEmail() {
        return adminEmail;
    }

    public void setAdEmail(String aEmail) {
        this.adminEmail = aEmail;
    }

    public boolean adminLogin() {
        boolean loginSuccessful;
        do {
            System.out.println("Enter your email:");
            String loginEmail = sc.next();
            System.out.println("Enter your password:");
            String loginPassword = sc.next();
    
            // Check if the credentials match
            if (adminEmail != null && adminEmail.equals(loginEmail) && getPassword().equals(loginPassword)) {
                System.out.println("Login success");
                loginSuccessful = true;
            } else {
                System.out.println("Wrong credentials! Login failed.");
                loginSuccessful = false;
            }
        } while (!loginSuccessful); 
    
        return loginSuccessful; 
    }
    

    public void adminChoice(List<Order.OrderDetail> orders, BakeryItems bakeryItems) {
        int adminOption;
        Menu menu = new Menu(bakeryItems); 
       
        do {
            System.out.println("1: Manage Menu\n2: View Report\n3: view menu\n4: Logout\nPlease choose an option(1,2,3,4)");
            adminOption = sc.nextInt();

            if (adminOption == 1) {
                manageMenu();
            } else if (adminOption == 2) {
                Report report=new Report(orders, bakeryItems);
                report.displayReport();
            }else if(adminOption==3){
                menu.adminMenu(); 
            }else if (adminOption == 4) {
                System.out.println("Logging out...");
            } else {
                System.out.println("Invalid choice. Please try again.");
            }

        } while (adminOption != 4);
    }

    public void adLoggedIn(List<Order.OrderDetail> orders, BakeryItems bakeryItems) {
        boolean adminLoginSuccessful = adminLogin();
        if (adminLoginSuccessful) {
            adminChoice(orders, bakeryItems);
        }
    }

    public void manageMenu() {
        int menuOption;
        do {
            System.out.println("1: Add Item\n2: Edit Item\n3: Delete Item\n4: Back to Main Menu\nPlease choose an option(1,2,3,4)");
            menuOption = sc.nextInt();

            if (menuOption == 1) {
                addBakeryItem();
            } else if (menuOption == 2) {
                bakeryItems.editItem();
            } else if (menuOption == 3) {
                bakeryItems.deleteItem();
            } else if (menuOption == 4) {
                System.out.println("Returning to main menu...");
            } else {
                System.out.println("Invalid choice. Please try again.");
            }

        } while (menuOption != 4);
    }

    public void addBakeryItem() {
        System.out.println("Enter item name:");
        String itemName = sc.next();
        System.out.println("Enter item price:");
        double itemPrice = sc.nextDouble();
        System.out.println("Enter item quantity:");
        int itemQuantity = sc.nextInt();
        bakeryItems.addItem(itemName, itemPrice, itemQuantity);
        System.out.println("Item added successfully!");
    }
    
}
