import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class WheeledDuffelBagService {
    public static List<WheeledDuffelBag> wheeledDuffelBagList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addNewItem() {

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

        wheeledDuffelBagList.add(bag);
        System.out.println("Bag added successfully!\n");
    }

    public static void editItem() {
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
                        System.out.println("Enter new  handle System: ");

                        bag.setHandleSystem(scanner.nextLine());

                        System.out.println(" handle System updated successfully.");
                    }
                    case 3 -> {
                        System.out.println("Enter new main Compartment Accessibility");
                        bag.setMainCompartmentAccessibility(scanner.nextLine());
                        System.out.println("material updated successfully");
                    }

                    case 4 -> System.out.println("Edit cancelled.");
                    default -> System.out.println("Invalid choice. No changes made.");
                }

            }
        }
    }


    public static void removeItem() {
        System.out.println("Choose an ID of a item  to Remove");
        Integer userInput = scanner.nextInt();
        if (userInput == null || userInput < 0) {
            System.out.println("Invalid input");
        } else if (isBagIdExists(userInput)) {
            for (int i = 0; i < wheeledDuffelBagList.size(); i++) {
                if (wheeledDuffelBagList.get(i).getId().equals(userInput)) {
                    wheeledDuffelBagList.remove(i);
                    System.out.println("Item removed successfully.");
                    return;
                }
            }

        } else {
            System.out.println("Id doesn't exist, Exiting");
        }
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





