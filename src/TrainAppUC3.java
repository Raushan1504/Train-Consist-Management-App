import java.util.HashSet;
import java.util.Set;

/**
 * UC3: Track Unique Bogie IDs (Set – HashSet)
 * This use case ensures that every bogie added to the system has a unique identifier.
 */
public class TrainAppUC3 {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App: UC3 ===");

        // 1. Create a HashSet to store unique Bogie IDs
        // HashSet automatically handles deduplication for us.
        Set<String> bogieIds = new HashSet<>();

        // 2. Add Bogie IDs to the set
        System.out.println("Registering bogies in the system...");
        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG103");

        // 3. Attempt to add a duplicate ID
        // In a List, this would create two entries. In a Set, it is ignored.
        System.out.println("Warning: Attempting to add duplicate ID 'BG101'...");
        bogieIds.add("BG101");

        // 4. Display the results
        System.out.println("\n--- Unique Bogie ID Registry ---");
        System.out.println("Registered IDs: " + bogieIds);
        System.out.println("Total Unique Bogies: " + bogieIds.size());

        // Note: Notice how the order might be different from insertion order.
        // HashSets do not guarantee order!
    }
}