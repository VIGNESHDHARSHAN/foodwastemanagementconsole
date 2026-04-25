import java.io.*;
import java.util.concurrent.ConcurrentHashMap;

public class FileManager {

    private static final String FILE_NAME = "food_data.txt";

    public static void saveFoodData(ConcurrentHashMap<Integer, FoodItem> foodMap) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (FoodItem f : foodMap.values()) {
                writer.write(f.getId() + "," +
                             f.getLocation() + "," +
                             f.getQuantity() + "," +
                             f.getStatus());
                writer.newLine();
            }

            System.out.println("Data saved successfully!");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static ConcurrentHashMap<Integer, FoodItem> loadFoodData() {

        ConcurrentHashMap<Integer, FoodItem> map = new ConcurrentHashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;
            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                String location = data[1];
                int qty = Integer.parseInt(data[2]);

                FoodItem f = new FoodItem(
                        id, "LoadedFood", "General",
                        qty, 5, location,
                        new Provider("LoadedProvider", location)
                );

                map.put(id, f);
            }

        } catch (IOException e) {
            System.out.println("No previous data found.");
        }

        return map;
    }
}