import java.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Scanner;

public class FoodWasteManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Provider provider = new Provider("City Hotel", "Downtown");
        NGO ngo = new NGO("Helping Hands", "Downtown");

        ConcurrentHashMap<Integer, FoodItem> foodMap = FileManager.loadFoodData();

        // Start expiry thread
        Thread expiryThread = new Thread(new ExpiryManager(foodMap));
        expiryThread.setDaemon(true);
        expiryThread.start();

        int foodId = foodMap.size() + 1;
        int choice;

        do {
            System.out.println("\n=== FOOD WASTE MANAGEMENT ===");
            System.out.println("1. Add Food");
            System.out.println("2. View Available Food");
            System.out.println("3. Claim Food");
            System.out.println("4. Generate Report");
            System.out.println("5. Exit");
            System.out.print("Choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Food Name: ");
                    String name = sc.nextLine();

                    System.out.print("Category: ");
                    String cat = sc.nextLine();

                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();

                    System.out.print("Expiry (hrs): ");
                    int exp = sc.nextInt();
                    sc.nextLine();

                    FoodItem food = new FoodItem(
                            foodId++, name, cat, qty, exp,
                            provider.getLocation(), provider
                    );

                    foodMap.put(food.getId(), food);
                    System.out.println("Food added!");
                    break;

                case 2:
                    foodMap.values().forEach(f -> {
                        if (f.getStatus() == FoodStatus.Available) {
                            f.displayFood();
                        }
                    });
                    break;

                case 3:
                    System.out.print("Food ID: ");
                    int id = sc.nextInt();

                    System.out.print("Quantity: ");
                    int q = sc.nextInt();

                    FoodItem f = foodMap.get(id);

                    if (f != null) {
                        ngo.claimFood(f, q);
                    } else {
                        System.out.println("Food not found!");
                    }
                    break;

                case 4:
                    Report.generateReport(new ArrayList<>(foodMap.values()));
                    break;

                case 5:
                    FileManager.saveFoodData(foodMap);
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);

        sc.close();
    }
}