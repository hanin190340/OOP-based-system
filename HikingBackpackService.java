import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HikingBackpackService {
    public static List<HikingBackpack> hikingBackpackList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addNewItem() {
        System.out.println("Adding Hiking Backpack Bag");
        HikingBackpack bag = new HikingBackpack();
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
        System.out.println("Enter internal Frame System : ");
        String Frame = scanner.nextLine();
        bag.setInternalFrameSystem(Frame);
        System.out.println("Does it hydration Reservoir Compatibility ? (true/false): ");
        boolean isHydration = scanner.nextBoolean();
        scanner.nextLine();
        bag.setHydrationReservoirCompatibility(isHydration);

        System.out.println("Enter the volume In Liters  :  ");
        int volume = scanner.nextInt();
        scanner.nextLine();
        bag.setVolumeInLiters(volume);

        hikingBackpackList.add(bag);
        System.out.println("Bag added successfully!\n");
    }

    public static void editItem() {
        System.out.println("Enter the ID of the bag to edit:");
        Integer idEdit = scanner.nextInt();
        while (idEdit == null || idEdit < 0 || !isBagIdExists(idEdit)) {
            System.out.println("The Item id is not found !! ,Please enter a valid ID: ");
            idEdit = scanner.nextInt();
            scanner.nextLine();
        }
        for (HikingBackpack bag : hikingBackpackList) {
            if (bag.getId().equals(idEdit)) {
                System.out.println("Which attribute would you like to edit?");
                System.out.println("""
                        1 - internal Frame System
                        2 - hydration Reservoir Compatibility
                        3 - volume In Liters
                        4 - Cancel
                        """);
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1 -> {
                        System.out.println("Enter new internal Frame System");
                        bag.setInternalFrameSystem(scanner.nextLine());
                        System.out.println("internal Frame System updated successfully.");
                    }
                    case 2 -> {
                        System.out.println("Enter new (Does it have a hydration Reservoir Compatibility(true/false): ");

                        bag.setHydrationReservoirCompatibility(scanner.nextBoolean());
                        scanner.nextLine();
                        System.out.println("hydration Reservoir Compatibility updated successfully.");
                    }
                    case 3 -> {
                        System.out.println("Enter new volume In Liters");
                        bag.setVolumeInLiters(scanner.nextInt());
                        System.out.println("volume In Liters updated successfully");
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
            for (int i = 0; i < hikingBackpackList.size(); i++) {
                if (hikingBackpackList.get(i).getId().equals(userInput)) {
                    hikingBackpackList.remove(i);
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
        for (HikingBackpack c : hikingBackpackList) {
            System.out.println("  ID: " + c.getId() +
                    " | internal Frame System: " + c.getInternalFrameSystem() +
                    " | hydration Reservoir Compatibility: " + c.isHydrationReservoirCompatibility() +
                    " | volume In Liters: " + c.getVolumeInLiters());
        }
    }

    public static boolean isBagIdExists(int id) {
        for (HikingBackpack bag : hikingBackpackList) {
            if (bag.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
}



