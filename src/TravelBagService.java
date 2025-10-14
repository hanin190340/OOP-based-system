import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class TravelBagService {
    public static List <TravelBag> travelBagList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);
    public static TravelBag addNewItem() {
        System.out.println("Adding Item");
        TravelBag bag = new TravelBag();
        System.out.println("Enter the ID where you want to add the Bag:");
        Integer id = scanner.nextInt();
        scanner.nextLine();
        while (id == null || id < 0 || isBagIdExists(id)) {
            System.out.println("This ID already exists. Please enter a different ID.");
            System.out.println("Enter Bag ID: ");
            id = scanner.nextInt();
            scanner.nextLine();
        }
        bag.setId(id);
        System.out.println("Enter capacity in liters: ");
        int capacity = scanner.nextInt();
        bag.setCapacityInLiters(capacity);
        scanner.nextLine();
        System.out.println("Does it have a water resistance ? (true/false): ");
        boolean haswaterresistance = scanner.nextBoolean();
        scanner.nextLine();
        bag.setHasWaterResistance(haswaterresistance);

        System.out.println("Enter the number of Compartments in bag :  ");
        int Compartments = scanner.nextInt();
        scanner.nextLine();
        bag.setNumberOfCompartments(Compartments);
return bag;

    }
public static void save (TravelBag travelBag){
    travelBagList.add(travelBag);
    System.out.println("Bag added successfully!\n");
}
    public static TravelBag editTravelBagInput() {
        if (travelBagList.isEmpty()) {
            System.out.println("No travel bags available to edit.");
            return null;
        }

        System.out.print("Enter the ID of the Travel Bag you want to edit: ");
        int idEdit = scanner.nextInt();
        scanner.nextLine();

        TravelBag selectedBag = null;
        for (TravelBag bag : travelBagList) {
            if (bag.getId() == idEdit) {
                selectedBag = bag;
                break;
            }
        }

        if (selectedBag == null) {
            System.out.println("TravelBag not found.");
            return null;
        }

        System.out.println("Which attribute would you like to edit?");
        System.out.println("""
            1 - Capacity in liters
            2 - Water resistance
            3 - Number of compartments
            4 - Cancel
            """);
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1 -> {
                System.out.print("Enter new capacity in liters: ");
                selectedBag.setCapacityInLiters(scanner.nextInt());
                scanner.nextLine();
                System.out.println("Capacity updated successfully.");
            }
            case 2 -> {
                System.out.print("Does it have water resistance? (true/false): ");
                selectedBag.setHasWaterResistance(scanner.nextBoolean());
                scanner.nextLine();
                System.out.println("Water resistance updated successfully.");
            }
            case 3 -> {
                System.out.print("Enter new number of compartments: ");
                selectedBag.setNumberOfCompartments(scanner.nextInt());
                scanner.nextLine();
                System.out.println("Number of compartments updated successfully.");
            }
            case 4 -> System.out.println("Edit cancelled.");
            default -> System.out.println("Invalid choice. No changes made.");
        }

        return selectedBag;
    }
    public static void update(TravelBag updatedBag) {
        if (updatedBag == null) {
            System.out.println("No updates to save.");
            return;
        }

        for (int i = 0; i < travelBagList.size(); i++) {
            if (travelBagList.get(i).getId() == updatedBag.getId()) {
                travelBagList.set(i, updatedBag);
                System.out.println("TravelBag updated successfully.");
                return;
            }
        }
        System.out.println("Updated TravelBag not found in the list.");
    }


    public static Integer getIdToRemove() {
        System.out.println("Choose an ID of a Travel Bag to remove:");
        Integer userInput = scanner.nextInt();
        scanner.nextLine();

        while (userInput == null || userInput < 0 || !isBagIdExists(userInput)) {
            System.out.println("Invalid or non-existing ID! Please enter a valid ID: ");
            userInput = scanner.nextInt();
            scanner.nextLine();
        }

        return userInput;
    }
    public static void remove(Integer id) {
        for (int i = 0; i < travelBagList.size(); i++) {
            if (travelBagList.get(i).getId().equals(id)) {
                travelBagList.remove(i);
                System.out.println("Travel Bag removed successfully.");
                return;
            }
        }
        System.out.println("ID not found. Nothing was removed.");
    }

    public static void displayAllItem() {
        System.out.println("Display All item ");
        for (TravelBag c :travelBagList) {
            System.out.println("  ID: " + c.getId() +
                    " | water resistance: " + c.isHasWaterResistance() +
                    " | Compartments: " + c.getNumberOfCompartments()+
                    " | capacity : " + c.getCapacityInLiters());
        }
    }

    public static boolean isBagIdExists(int id) {
        for (TravelBag bag : travelBagList) {
            if (bag.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
}
