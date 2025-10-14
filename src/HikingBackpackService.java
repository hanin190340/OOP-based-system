import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class HikingBackpackService {
    public static List<HikingBackpack> hikingBackpackList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static HikingBackpack addNewItem() {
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


        return bag;
    }
    public static void save (HikingBackpack hikingBackpack) {
        hikingBackpackList.add(hikingBackpack);
        System.out.println("Bag added successfully!\n");
    }

    public static HikingBackpack editInput() {
        System.out.println("Enter the ID of the bag to edit:");
        Integer idEdit = scanner.nextInt();
        scanner.nextLine();

        while (idEdit == null || idEdit < 0 || !isBagIdExists(idEdit)) {
            System.out.println("The Item ID is not found! Please enter a valid ID:");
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
                        System.out.println("Enter new internal Frame System:");
                        bag.setInternalFrameSystem(scanner.nextLine());
                        System.out.println("Internal Frame System updated successfully.");
                    }
                    case 2 -> {
                        System.out.println("Enter new hydration Reservoir Compatibility (true/false):");
                        bag.setHydrationReservoirCompatibility(scanner.nextBoolean());
                        scanner.nextLine();
                        System.out.println("Hydration Reservoir Compatibility updated successfully.");
                    }
                    case 3 -> {
                        System.out.println("Enter new volume In Liters:");
                        bag.setVolumeInLiters(scanner.nextInt());
                        scanner.nextLine();
                        System.out.println("Volume In Liters updated successfully.");
                    }
                    case 4 -> System.out.println("Edit cancelled.");
                    default -> System.out.println("Invalid choice. No changes made.");
                }

                return bag; // return updated object
            }
        }

        return null; // if ID not matched
    }
    public static void update(HikingBackpack updatedBag) {
        if (updatedBag == null) {
            System.out.println("No updates to save.");
            return;
        }

        for (int i = 0; i < hikingBackpackList.size(); i++) {
            if (hikingBackpackList.get(i).getId().equals(updatedBag.getId())) {
                hikingBackpackList.set(i, updatedBag); // Not really needed since object is edited in place
                System.out.println("Hiking Backpack updated in the list.");
                return;
            }
        }

        System.out.println("Updated Hiking Backpack not found in list.");
    }



    public static Integer getHikingBackpackIdToRemove() {
        if (hikingBackpackList.isEmpty()) {
            System.out.println("No hiking backpacks available to remove.");
            return null;
        }

        System.out.print("Enter the ID of the Hiking Backpack to remove: ");
        Integer id = scanner.nextInt();
        scanner.nextLine();
        return id;
    }
    public static void remove(Integer id) {
        if (id == null || id < 0) {
            System.out.println("Invalid input");
            return;
        }

        if (isBagIdExists(id)) {
            for (int i = 0; i < hikingBackpackList.size(); i++) {
                if (hikingBackpackList.get(i).getId().equals(id)) {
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



