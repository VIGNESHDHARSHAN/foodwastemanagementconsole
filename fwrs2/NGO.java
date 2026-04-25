public class NGO extends User {

    public NGO(String name, String location) {
        super(name, location);
    }

    public void claimFood(FoodItem food, int qty) {

        if (!food.getLocation().equalsIgnoreCase(location)) {
            System.out.println("Food location mismatch!");
            return;
        }

        if (food.getStatus() == FoodStatus.Available) {
            food.claimFood(qty);
            System.out.println("Food claimed successfully!");
        } else {
            System.out.println("Food not available!");
        }
    }
}