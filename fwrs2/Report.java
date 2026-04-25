import java.util.ArrayList;

public class Report {

    public static void generateReport(ArrayList<FoodItem> foodList) {

        System.out.println("\n===== FOOD REPORT =====");

        int totalFood = 0;
        int claimedFood = 0;

        for (FoodItem f : foodList) {

            Provider p = f.getProvider();

            System.out.println("Food ID: " + f.getId());
            System.out.println("Provider: " + p.getName());
            System.out.println("Location: " + f.getLocation());
            System.out.println("Quantity: " + f.getQuantity());
            System.out.println("Status: " + f.getStatus());
            System.out.println("-----------------------");

            totalFood += f.getQuantity();

            if (f.getStatus() == FoodStatus.Claimed ||
                f.getStatus() == FoodStatus.PickedUp) {
                claimedFood += f.getQuantity();
            }
        }

        System.out.println("Total Food: " + totalFood);
        System.out.println("Total Claimed: " + claimedFood);
    }
}