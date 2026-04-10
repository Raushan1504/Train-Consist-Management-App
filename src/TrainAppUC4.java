import java.util.LinkedList;
/**
 * UC4: Maintain Ordered Bogie IDs (LinkedList)
 * This use case simulates the physical chaining of bogies in a specific sequence.
 */
public class TrainAppUC4 {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App: UC4 ===");
        // 1. Create a LinkedList to represent the physical train consist
        LinkedList<String> trainChain = new LinkedList<>();
        // 2. Build the initial train sequence
        // addLast() ensures the bogie is coupled to the end of the current chain
        trainChain.addLast("Engine");
        trainChain.addLast("Sleeper");
        trainChain.addLast("AC Coach");
        trainChain.addLast("Cargo Van");
        trainChain.addLast("Guard Coach");
        System.out.println("Initial Train Formation: " + trainChain);
        // 3. Insert a Pantry Car at position 2 (Index 2)
        // This simulates uncoupling the train in the middle to insert a new bogie.
        System.out.println("\nInserting 'Pantry Car' at position 2...");
        trainChain.add(2, "Pantry Car");
        System.out.println("Updated Formation: " + trainChain);
        // 4. Remove the first and last bogie
        // removeFirst() is often used when an engine is detached at a station
        System.out.println("\nDetaching Engine and Guard Coach...");
        trainChain.removeFirst();
        trainChain.removeLast();

        // 5. Display the final ordered consist
        System.out.println("Final Consist (Ordered): " + trainChain);
        System.out.println("Total Bogies remaining: " + trainChain.size());
    }
}
