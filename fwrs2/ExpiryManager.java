import java.util.concurrent.ConcurrentHashMap;

public class ExpiryManager implements Runnable {

    private ConcurrentHashMap<Integer, FoodItem> foodMap;

    public ExpiryManager(ConcurrentHashMap<Integer, FoodItem> foodMap) {
        this.foodMap = foodMap;
    }

    @Override
    public void run() {
        while (true) {
            try {
                for (FoodItem food : foodMap.values()) {
                    if (food.getStatus() == FoodStatus.Available && food.isExpired()) {
                        food.markExpired();
                        System.out.println("Food ID " + food.getId() + " expired!");
                    }
                }
                Thread.sleep(5000);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}