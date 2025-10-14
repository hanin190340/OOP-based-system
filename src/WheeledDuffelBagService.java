import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class WheeledDuffelBagService {
    public static List<WheeledDuffelBag> wheeledDuffelBagList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static WheeledDuffelBag addNewItem() {

        System.out.println("Adding Wheeled Duffel Bag");
        WheeledDuffelBag bag = new WheeledDuffelBag();
        System.out.println("Enter the ID where you want to add the Wheeled Duffel Bag: ");
        Integer id = scanner.nextInt();
        scanner.nextLine();
        while (id == null || id < 0 || isBagIdExists(id)) {
            System.out.println("This ID already exists. Please enter a different ID.");
            System.out.println("Enter Bag ID: ");
            id = scanner.nextInt();
            scanner.nextLine();
        }

        bag.setId(id);
        System.out.println("Enter  wheel Type: ");
        String Type = scanner.nextLine();
        bag.setWheelType(Type);
        System.out.println("Enter handle System: ");
        String handleSystem = scanner.nextLine();
        bag.setHandleSystem(handleSystem);
        System.out.println("Enter main Compartment Accessibility: ");
        String Compartment = scanner.nextLine();
        bag.setMainCompartmentAccessibility(Compartment);

      return bag;
    }
    public static void save (WheeledDuffelBag wheeledDuffelBag){
        wheeledDuffelBagList.add(wheeledDuffelBag);
        System.out.println("  wheeled Duffel Bag added successfully!\n");
    }


    public static WheeledDuffelBag editInput() {
        System.out.println("Enter the ID of the bag to edit:");
        Integer idEdit = scanner.nextInt();
        scanner.nextLine();

        while (idEdit == null || idEdit < 0 || !isBagIdExists(idEdit)) {
            System.out.println("The Item id is not found !! ,Please enter a valid ID: ");
            idEdit = scanner.nextInt();
            scanner.nextLine();
        }

        for (WheeledDuffelBag bag : wheeledDuffelBagList) {
            if (bag.getId().equals(idEdit)) {
                System.out.println("Which attribute would you like to edit?");
                System.out.println("""
                    1 - wheel Type
                    2 - handle System
                    3 - main Compartment Accessibility
                    4 - Cancel
                    """);
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> {
                        System.out.println("Enter new wheel Type");
                        bag.setWheelType(scanner.nextLine());
                        System.out.println("wheel Type updated successfully.");
                    }
                    case 2 -> {
                        System.out.println("Enter new handle System: ");
                        bag.setHandleSystem(scanner.nextLine());
                        System.out.println("handle System updated successfully.");
                    }
                    case 3 -> {
                        System.out.println("Enter new main Compartment Accessibility");
                        bag.setMainCompartmentAccessibility(scanner.nextLine());
                        System.out.println("main Compartment Accessibility updated successfully");
                    }
                    case 4 -> System.out.println("Edit cancelled.");
                    default -> System.out.println("Invalid choice. No changes made.");
                }

                return bag;
            }
        }

        System.out.println("Bag with given ID not found.");
        return null;
    }


    public static void update(WheeledDuffelBag updatedBag) {
        if (updatedBag == null) {
            System.out.println("No updates to save.");
            return;
        }

        for (int i = 0; i < wheeledDuffelBagList.size(); i++) {
            if (wheeledDuffelBagList.get(i).getId().equals(updatedBag.getId())) {
                wheeledDuffelBagList.set(i, updatedBag);
                System.out.println("WheeledDuffelBag updated successfully.");
                return;
            }
        }

        System.out.println("Updated WheeledDuffelBag not found in list.");
    }




    public static Integer removeInput() {
        System.out.println("Choose an ID of an item to Remove:");
        Integer userInput = scanner.nextInt();
        scanner.nextLine();
        if (userInput == null || userInput < 0) {
            System.out.println("Invalid input");
            return null;
        }
        if (!isBagIdExists(userInput)) {
            System.out.println("Id doesn't exist, Exiting");
            return null;
        }
        return userInput;
    }


    public static void removeItemById(Integer id) {
        if (id == null) {
            System.out.println("No valid ID provided. Removal cancelled.");
            return;
        }
        for (int i = 0; i < wheeledDuffelBagList.size(); i++) {
            if (wheeledDuffelBagList.get(i).getId().equals(id)) {
                wheeledDuffelBagList.remove(i);
                System.out.println("Item removed successfully.");
                return;
            }
        }
        System.out.println("Item not found in list.");
    }


    public static void displayAllItem() {
        System.out.println("Display All item ");
        for (WheeledDuffelBag c : wheeledDuffelBagList) {
            System.out.println("  ID: " + c.getId() +
                    " | handle System " + c.getHandleSystem() +
                    " |  wheel Type: " + c.getWheelType() +
                    " | main Compartment Accessibility : " + c.getMainCompartmentAccessibility());
        }
    }

    public static boolean isBagIdExists(int id) {
        for (WheeledDuffelBag bag : wheeledDuffelBagList) {
            if (bag.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
}





