import java.util.ArrayList;
import java.util.List;

/**
 * UC1: Initialize Train and Display Consist Summary
 * This class serves as the entry point for the Train Consist Management App.
 */
public class TrainAppUC1 {

    public static void main(String[] args) {
        // 1. Print Welcome Message
        System.out.println("=== Train Consist Management App ===");

        // 2. Initialize an empty List to hold Bogies
        // We use the List interface for abstraction and ArrayList for dynamic sizing.
        List<String> consist = new ArrayList<>();

        // 3. Display Initial Consist Summary
        // The size() method confirms the list is currently empty.
        System.out.println("Initializing train consist...");
        System.out.println("Initial bogie count: " + consist.size());

        System.out.println("------------------------------------");
        System.out.println("System ready for bogie assignment.");
    }
}