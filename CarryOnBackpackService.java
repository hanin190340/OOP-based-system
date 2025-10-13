import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CarryOnBackpackService {


    public static List<CarryOnBackpack> onBackpackList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addNewItem() {
        System.out.println("Adding Carry On Backpack Bag ");
        CarryOnBackpack bag = new CarryOnBackpack();
        System.out.println("Enter the ID where you want to add the Carry On Backpack Bag:");
        Integer id = scanner.nextInt();
        scanner.nextLine();
        while (id == null || id < 0 || isBagIdExists(id)) {
            System.out.println("This ID already exists. Please enter a different ID.");
            System.out.println("Enter  Carry On Backpack Bag ID: ");
            id = scanner.nextInt();
            scanner.nextLine();
        }
        bag.setId(id);
        System.out.println("Enter airline Compliance Dimensions: ");
        String Dimensions = scanner.nextLine();
        bag.setAirlineComplianceDimensions(Dimensions);
        System.out.println("Does it  tsa Friendly Laptop Compartment ? (true/false): ");
        boolean hasCompartment = scanner.nextBoolean();
        scanner.nextLine();
        bag.setTsaFriendlyLaptopCompartment(hasCompartment);
        System.out.println("Does it stowable Shoulder Straps? (true/false): ");
        boolean ShoulderStraps = scanner.nextBoolean();
        scanner.nextLine();
        bag.setStowableShoulderStraps(ShoulderStraps);
        onBackpackList.add(bag);
        System.out.println(" Clutch Bag added successfully!\n");
    }

    public static void editItem() {
        System.out.println("Enter the ID of the bag to edit:");
        Integer idEdit = scanner.nextInt();
        while (idEdit == null || idEdit < 0 || !isBagIdExists(idEdit)) {
            System.out.println("The Item id is not found !! ,Please enter a valid ID: ");
            idEdit = scanner.nextInt();
            scanner.nextLine();
        }
        for (CarryOnBackpack bag : onBackpackList) {
            if (bag.getId().equals(idEdit)) {
                System.out.println("Which attribute would you like to edit?");
                System.out.println("""
                        1 - airline Compliance Dimensions
                        2 - tsa Friendly Laptop Compartment ?
                        3 - stowable Shoulder Straps ?
                        4 - Cancel
                        """);
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1 -> {
                        System.out.println("Enter new airline Compliance Dimensions");
                        bag.setAirlineComplianceDimensions(scanner.nextLine());
                        System.out.println("airline Compliance Dimensions updated successfully.");
                    }
                    case 2 -> {
                        System.out.println("Enter new tsa Friendly Laptop Compartment  (true/false): ");

                        bag.setTsaFriendlyLaptopCompartment(scanner.nextBoolean());
                        scanner.nextLine();
                        System.out.println(" updated successfully.");
                    }
                    case 3 -> {
                        System.out.println("Enter new stowable Shoulder Straps (true/false):");
                        bag.setStowableShoulderStraps(scanner.nextBoolean());
                        scanner.nextLine();
                        System.out.println(" updated successfully");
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
            for (int i = 0; i < onBackpackList.size(); i++) {
                if (onBackpackList.get(i).getId().equals(userInput)) {
                    onBackpackList.remove(i);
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
        for (CarryOnBackpack c : onBackpackList) {
            System.out.println("  ID: " + c.getId() +
                    " | stowable Shoulder Straps: " + c.isStowableShoulderStraps() +
                    " | tsa Friendly Laptop Compartment: " + c.isTsaFriendlyLaptopCompartment() +
                    " | airline Compliance Dimensions : " + c.getAirlineComplianceDimensions());
        }
    }

    public static boolean isBagIdExists(int id) {
        for (CarryOnBackpack bag : onBackpackList) {
            if (bag.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
}

