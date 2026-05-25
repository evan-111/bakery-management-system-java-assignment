import java.util.*;
public class User {
    protected String password;
    protected BakeryItems bakeryItems;
    protected static List<User> users = new ArrayList<>(); // List to store all users

    public User() {
        // Default constructor
    }

    public User(String password, BakeryItems bakeryItems) {
        this.password = password;
        this.bakeryItems = bakeryItems;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public BakeryItems getBakeryItems() {
        return bakeryItems;
    }

    public void setBakeryItems(BakeryItems bakeryItems) {
        this.bakeryItems = bakeryItems;
    }

    // Method to add a user to the list
    public static void addUser(User user) {
        users.add(user);
    }

 
    public static User findUserByUsername(String username) {
        for (User user : users) {
            if (user instanceof Customer && ((Customer) user).getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }

    public static User findUserByEmail(String email) {
        for (User user : users) {
            if (user instanceof Customer && ((Customer) user).getEmail().equals(email)) {
                return user;
            }
        }
        return null;
    }
}
