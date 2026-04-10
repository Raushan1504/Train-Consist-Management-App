import java.util.HashMap;
import java.util.Map;

/**
 * UC6: Map Bogie to Capacity (HashMap)
 * This use case introduces key-value pairs to store operational data.
 */
public class TrainAppUC6 {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App: UC6 ===");

        // 1. Create a HashMap to store Bogie Name (String) and Capacity (Integer)
        // HashMap is ideal for high-speed data retrieval.
        Map<String, Integer> bogieCapacities = new HashMap<>();

        // 2. Insert key-value pairs using put()
        // Here, the "Key" is the bogie type, and the "Value" is the capacity.
        bogieCapacities.put("Sleeper", 72);
        bogieCapacities.put("AC Chair", 56);
        bogieCapacities.put("First Class", 24);
        bogieCapacities.put("Rectangular Goods", 100); // 100 tons
        bogieCapacities.put("Cylindrical Goods", 80);  // 80 tons

        System.out.println("Bogie capacities have been registered.\n");

        // 3. Iterate through the map using entrySet()
        // entrySet() allows us to access both the Key and the Value in one loop.
        System.out.println("--- Train Capacity Manifest ---");
        for (Map.Entry<String, Integer> entry : bogieCapacities.entrySet()) {
            System.out.println("Bogie Type: " + entry.getKey() +
                    " | Capacity: " + entry.getValue());
        }

        // 4. Demonstrate Fast Lookup
        // Imagine a passenger wants to know the capacity of 'AC Chair'
        String searchKey = "AC Chair";
        if (bogieCapacities.containsKey(searchKey)) {
            System.out.println("\nQuick Search: " + searchKey + " has a capacity of " +
                    bogieCapacities.get(searchKey) + " seats.");
        }
    }
}