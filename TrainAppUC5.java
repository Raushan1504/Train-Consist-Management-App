import java.util.LinkedHashSet;
import java.util.Set;

/**
 * UC5: Preserve Insertion Order of Bogies (LinkedHashSet)
 * This use case ensures both uniqueness and physical sequence preservation.
 */
public class TrainAppUC5 {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App: UC5 ===");

        // 1. Create a LinkedHashSet to represent the train formation
        // It uses a Hash Table for uniqueness and a Linked List for order.
        Set<String> trainFormation = new LinkedHashSet<>();

        // 2. Attach bogies in a specific sequence
        System.out.println("Coupling bogies to the engine...");
        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        trainFormation.add("Guard");

        // 3. Attempt to attach a duplicate bogie (Safety check)
        // The system should ignore this without throwing an error.
        System.out.println("Emergency Check: Attempting to re-attach 'Sleeper'...");
        boolean isAdded = trainFormation.add("Sleeper");

        if (!isAdded) {
            System.out.println("Validation Alert: Bogie 'Sleeper' is already attached. Duplicate ignored.");
        }

        // 4. Display the final formation
        // Notice that the order is exactly as added, unlike a regular HashSet.
        System.out.println("\n--- Final Train Formation (Ordered & Unique) ---");
        System.out.println("Consist: " + trainFormation);
        System.out.println("Total Bogie Count: " + trainFormation.size());
    }
}