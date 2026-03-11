import java.util.*;

// CO2: Abstract Data Type using Class
class Donation {

    String donorName;
    String donorPhone;
    String foodItem;
    String quantity;
    String location;
    String bestBefore;
    String details;

    Donation(String donorName,String donorPhone,String foodItem,String quantity,
             String location,String bestBefore,String details)
    {
        this.donorName = donorName;
        this.donorPhone = donorPhone;
        this.foodItem = foodItem;
        this.quantity = quantity;
        this.location = location;
        this.bestBefore = bestBefore;
        this.details = details;
    }

    public void display()
    {

        System.out.println("---------------------------------");
        System.out.println(" Donor Name      : " + donorName);
        System.out.println(" Phone Number    : " + donorPhone);
        System.out.println(" Food Item       : " + foodItem);
        System.out.println(" Quantity        : " + quantity);
        System.out.println(" Location        : " + location);
        System.out.println(" Best Before     : " + bestBefore);
        System.out.println(" Details         : " + details);
        System.out.println("---------------------------------");

    }
}

public class FoodDonationSystem {

    static Scanner sc = new Scanner(System.in);

    // CO4: HashMap for login
    static HashMap<String,String> users = new HashMap<>();

    // CO2: ArrayList for pending donations
    static ArrayList<Donation> donations = new ArrayList<>();

    // CO3: Queue for processing donations
    static Queue<Donation> donationQueue = new LinkedList<>();

    // CO3: Stack for donation history
    static Stack<Donation> donationHistory = new Stack<>();

    static String currentUser="";
    static String currentPhone="";

    public static void main(String[] args)
    {

        int choice;

        do{

            showMenu();

            choice=sc.nextInt();
            sc.nextLine();

            switch(choice)
            {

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
                    processDonation();
                    break;

                case 5:
                    showHistory();
                    break;

                case 6:
                    searchDonation();
                    break;

                case 7:
                    showStatistics();
                    break;

                case 8:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        }while(choice!=8);

    }

    static void showMenu()
    {

        System.out.println("\n========== FOOD DONATION SYSTEM ==========");

        System.out.println("1. Login");
        System.out.println("2. Donate Food");
        System.out.println("3. View Pending Donations");
        System.out.println("4. Collect Donation");
        System.out.println("5. View Donation History");
        System.out.println("6. Search Donation");
        System.out.println("7. Donation Statistics");
        System.out.println("8. Exit");

        System.out.print("Enter choice: ");

    }

    // Login
    static void login()
    {

        System.out.print("Enter Name: ");
        currentUser=sc.nextLine();

        System.out.print("Enter Phone: ");
        currentPhone=sc.nextLine();

        if(currentPhone.length()!=10)
        {
            System.out.println("Invalid phone number");
            currentUser="";
            return;
        }

        users.put(currentUser,currentPhone);

        System.out.println("Login successful");

    }

    // Add Donation
    static void addDonation()
    {

        if(currentUser.equals(""))
        {
            System.out.println("Please login first");
            return;
        }

        System.out.print("Food Item: ");
        String food=sc.nextLine();

        System.out.print("Quantity: ");
        String quantity=sc.nextLine();

        System.out.print("Location: ");
        String location=sc.nextLine();

        System.out.print("Best Before Date(YYYY-MM-DD): ");
        String date=sc.nextLine();

        System.out.print("Details: ");
        String details=sc.nextLine();

        // store donor name and phone inside donation
        Donation d=new Donation(currentUser,currentPhone,food,quantity,location,date,details);

        donations.add(d);
        donationQueue.add(d);6

        System.out.println("Donation submitted successfully");

    }

    // View pending donations
    static void viewDonations()
    {

        if(donations.isEmpty())
        {
            System.out.println("No pending donations");
            return;
        }

        for(Donation d : donations)
        {
            d.display();
        }

    }

    // Process donation
    static void processDonation()
    {

        if(donationQueue.isEmpty())
        {
            System.out.println("No donations to process");
            return;
        }

        Donation d=donationQueue.poll();

        System.out.println("Donation collected successfully");

        d.display();

        donations.remove(d);

        donationHistory.push(d);

    }

    // Show history
    static void showHistory()
    {

        if(donationHistory.isEmpty())
        {
            System.out.println("No donation history");
            return;
        }

        for(Donation d : donationHistory)
        {
            d.display();
        }

    }

    // Search donation
    static void searchDonation()
    {

        System.out.print("Enter food item to search: ");
        String key=sc.nextLine();

        boolean found=false;

        for(Donation d : donations)
        {

            if(d.foodItem.equalsIgnoreCase(key))
            {

                System.out.println("Donation found");

                d.display();

                found=true;

            }

        }

        if(!found)
        System.out.println("Donation not found");

    }

    // Statistics
    static void showStatistics()
    {

        System.out.println("\n===== DONATION STATISTICS =====");

        System.out.println("Total Pending Donations: "+donations.size());
        System.out.println("Total Collected Donations: "+donationHistory.size());
        System.out.println("Processing Queue Size: "+donationQueue.size());

    }

}