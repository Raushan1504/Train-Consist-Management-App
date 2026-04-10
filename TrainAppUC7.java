import java.util.ArrayList;
import java.util.List;

// 1. Define the Custom Bogie Class
class Bogie {
    String id;
    String type;
    int capacity;

    // Constructor to initialize the bogie
    Bogie(String id, String type, int capacity) {
        this.id = id;
        this.type = type;
        this.capacity = capacity;
    }

    // Method to display bogie details
    void displayInfo() {
        System.out.println("ID: " + id + " | Type: " + type + " | Capacity: " + capacity);
    }
}

public class TrainAppUC7 {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App: UC7 ===");

        // 2. Create a List to hold Bogie OBJECTS (not just Strings)
        List<Bogie> trainConsist = new ArrayList<>();

        // 3. Create objects and add them to the list
        trainConsist.add(new Bogie("B101", "Sleeper", 72));
        trainConsist.add(new Bogie("B102", "AC Chair", 56));
        trainConsist.add(new Bogie("B103", "First Class", 24));

        // 4. Iterate and display the full consist details
        System.out.println("Current Train Formation Details:");
        for (Bogie b : trainConsist) {
            b.displayInfo();
        }

        System.out.println("\nTotal Bogies in Consist: " + trainConsist.size());
    }
}