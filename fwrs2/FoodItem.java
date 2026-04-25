public class FoodItem {

    private int id;
    private String foodName;
    private String category;
    private int quantity;
    private int expiryHours;
    private String location;
    private FoodStatus status;
    private Provider provider;
    private long createdTime;

    public FoodItem(int id, String foodName, String category,
                    int quantity, int expiryHours,
                    String location, Provider provider) {

        this.id = id;
        this.foodName = foodName;
        this.category = category;
        this.quantity = quantity;
        this.expiryHours = expiryHours;
        this.location = location;
        this.provider = provider;
        this.status = FoodStatus.Available;
        this.createdTime = System.currentTimeMillis();
    }

    public int getId() { return id; }
    public FoodStatus getStatus() { return status; }
    public String getLocation() { return location; }
    public int getQuantity() { return quantity; }
    public Provider getProvider() { return provider; }

    public synchronized void claimFood(int qty) {
        if (status == FoodStatus.Available && qty <= quantity) {
            quantity -= qty;
            if (quantity == 0) {
                status = FoodStatus.Claimed;
            }
        }
    }

    public synchronized void confirmPickup() {
        if (status == FoodStatus.Claimed) {
            status = FoodStatus.PickedUp;
        }
    }

    public synchronized void markExpired() {
        status = FoodStatus.Expired;
    }

    public boolean isExpired() {
        long current = System.currentTimeMillis();
        long hoursPassed = (current - createdTime) / (1000 * 60 * 60);
        return hoursPassed >= expiryHours;
    }

    public void displayFood() {
        System.out.println("Food ID: " + id);
        System.out.println("Name: " + foodName);
        System.out.println("Category: " + category);
        System.out.println("Quantity: " + quantity);
        System.out.println("Expiry: " + expiryHours + " hrs");
        System.out.println("Location: " + location);
        System.out.println("Status: " + status);
        System.out.println("Provider: " + provider.getName());
        System.out.println("-------------------------");
    }
}