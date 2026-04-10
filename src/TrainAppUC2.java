import java.util.ArrayList;
import java.util.List;

public class TrainAppUC2 {

    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App: UC2 ===");

        // 1. Create an ArrayList for passenger bogies
        List<String> passengerBogies = new ArrayList<>();

        // 2. Add bogies: Sleeper, AC Chair, First Class
        // The add() method appends elements to the end of the list
        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        System.out.println("Bogies added to the train.");
        System.out.println("Current Consist: " + passengerBogies);

        // 3. Remove a bogie (e.g., AC Chair)
        // remove() searches for the object and deletes it, shifting others to fill the gap
        System.out.println("\nRemoving 'AC Chair' for maintenance...");
        passengerBogies.remove("AC Chair");
        System.out.println("Updated Consist: " + passengerBogies);

        // 4. Check for existence using contains()
        // This is a boolean check to see if a specific bogie is in the list
        System.out.print("\nChecking for 'Sleeper' bogie: ");
        if (passengerBogies.contains("Sleeper")) {
            System.out.println("Found! The Sleeper bogie is attached.");
        } else {
            System.out.println("Not Found! The Sleeper bogie is missing.");
        }

        // 5. Final State Summary
        System.out.println("\n--- Final Consist Summary ---");
        System.out.println("Total Passenger Bogies: " + passengerBogies.size());
        System.out.println("Final List: " + passengerBogies);
    }
}