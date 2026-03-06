import java.util.*;

// Donation ADT
class Donation {
    String foodItem;
    String quantity;
    String location;
    String bestBefore;
    String details;

    public Donation(String foodItem, String quantity, String location,
                    String bestBefore, String details) {
        this.foodItem = foodItem;
        this.quantity = quantity;
        this.location = location;
        this.bestBefore = bestBefore;
        this.details = details;
    }

    public void display(String name, String phone) {
        System.out.println("---------------------------------");
        System.out.println("Donor Name: " + name);
        System.out.println("Mobile Number: " + phone);
        System.out.println("Food Item: " + foodItem);
        System.out.println("Quantity: " + quantity);
        System.out.println("Location: " + location);
        System.out.println("Best Before: " + bestBefore);
        System.out.println("Details: " + details);
        System.out.println("---------------------------------");
    }
}

// Main Class
public class FoodDonationSystem {

    static Scanner sc = new Scanner(System.in);

    // HashMap for storing login users (CO4 - Hashing)
    static HashMap<String, String> users = new HashMap<>();

    // ArrayList for storing donations (CO2 - ADT using ArrayList)
    static ArrayList<Donation> donations = new ArrayList<>();

    static String currentUser = "";
    static String currentPhone = "";

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n==== Donate Food And Reduce Hunger ====");
            System.out.println("1. Login");
            System.out.println("2. Donate Food");
            System.out.println("3. View Donations");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    login();
                    break;
                case 2:
                    addDonation();
                    break;
                case 3:
                    viewDonations();
                    break;
                case 4:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 4);
    }

    // Login Method (HashMap usage)
    static void login() {
        System.out.print("Enter Name: ");
        currentUser = sc.nextLine();

        System.out.print("Enter Phone (10 digits): ");
        currentPhone = sc.nextLine();

        if (currentPhone.length() != 10) {
            System.out.println("Invalid Phone Number!");
            return;
        }

        users.put(currentUser, currentPhone);
        System.out.println("Login Successful!");
    }

    // Add Donation
    static void addDonation() {

        if (currentUser.equals("")) {
            System.out.println("Please login first!");
            return;
        }

        System.out.print("Food Item Name: ");
        String food = sc.nextLine();

        System.out.print("Quantity: ");
        String quantity = sc.nextLine();

        System.out.print("Pickup Location: ");
        String location = sc.nextLine();

        System.out.print("Best Before (YYYY-MM-DD): ");
        String date = sc.nextLine();

        System.out.print("Additional Details: ");
        String details = sc.nextLine();

        Donation d = new Donation(food, quantity, location, date, details);

        donations.add(d);  // ArrayList insertion

        System.out.println("Donation Submitted Successfully!");
    }

    // View Donations
    static void viewDonations() {

        if (donations.isEmpty()) {
            System.out.println("No donation submitted yet.");
            return;
        }

        for (Donation d : donations) {
            d.display(currentUser, currentPhone);
        }
    }
}