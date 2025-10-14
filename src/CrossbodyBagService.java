import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CrossbodyBagService {

    public static List<CrossbodyBag> crossbodyBagList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static CrossbodyBag addNewItem() {
        System.out.println("Adding Cross body Bag");
        CrossbodyBag bag = new CrossbodyBag();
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
        System.out.println("Enter dimensions : ");
        String dimensions = scanner.nextLine();
        bag.setDimensions(dimensions);
        System.out.println("Does it strap Adjustability ? (true/false): ");
        boolean strapAdjustability = scanner.nextBoolean();
        scanner.nextLine();
        bag.setStrapAdjustability(strapAdjustability);

        System.out.println("Enter the number of Pockets in bag :  ");
        int Pockets = scanner.nextInt();
        scanner.nextLine();
        bag.setNumberOfPockets(Pockets);
        return bag;
    }

    public static void save(CrossbodyBag crossbodyBag) {
        crossbodyBagList.add(crossbodyBag);
        System.out.println(" Crossbody Bag added successfully!\n");
    }

    public static CrossbodyBag editItem() {
        System.out.println("Enter the ID of the bag to edit:");
        Integer idEdit = scanner.nextInt();
        while (idEdit == null || idEdit < 0 || !isBagIdExists(idEdit)) {
            System.out.println("The Item id is not found !! ,Please enter a valid ID: ");
            idEdit = scanner.nextInt();
            scanner.nextLine();
        }
        for (CrossbodyBag bag : crossbodyBagList) {
            if (bag.getId().equals(idEdit)) {
                System.out.println("Which attribute would you like to edit?");
                System.out.println("""
                        1 -  number Of Pockets
                        2 - strap Adjustability
                        3 - dimensions
                        4 - Cancel
                        """);
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1 -> {
                        System.out.println("Enter new number Of Pockets");
                        bag.setNumberOfPockets(scanner.nextInt());
                        System.out.println("number Of Pockets updated successfully.");
                    }
                    case 2 -> {
                        System.out.println("Enter new (Does it have a strap Adjustability(true/false): ");

                        bag.setStrapAdjustability(scanner.nextBoolean());
                        scanner.nextLine();
                        System.out.println("strap Adjustability updated successfully.");
                    }
                    case 3 -> {
                        System.out.println("Enter new dimensions");
                        bag.setDimensions(scanner.nextLine());
                        System.out.println("dimensions updated successfully");
                    }

                    case 4 -> System.out.println("Edit cancelled.");
                    default -> System.out.println("Invalid choice. No changes made.");
                }
                return bag;
            }
        }
        return null;
    }

    public static void update(CrossbodyBag updatedBag) {
        if (updatedBag == null) {
            System.out.println("No updates to save.");
            return;
        }

        for (int i = 0; i < crossbodyBagList.size(); i++) {
            if (crossbodyBagList.get(i).getId().equals(updatedBag.getId())) {
                crossbodyBagList.set(i, updatedBag); // already updated, but keeping logic consistent
                System.out.println("Crossbody Bag updated in list.");
                return;
            }
        }

        System.out.println("Updated Crossbody Bag not found in list.");
    }


    public static Integer getCrossbodyBagIdToRemove() {
        if (crossbodyBagList.isEmpty()) {
            System.out.println("No crossbody bags available to remove.");
            return null;
        }

        System.out.print("Enter the ID of the Crossbody Bag to remove: ");
        Integer id = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline
        return id;
    }

    public static void remove(Integer id) {
        if (id == null || id < 0) {
            System.out.println("Invalid input. No item removed.");
            return;
        }

        if (isBagIdExists(id)) {
            for (int i = 0; i < crossbodyBagList.size(); i++) {
                if (crossbodyBagList.get(i).getId().equals(id)) {
                    crossbodyBagList.remove(i);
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
        for (CrossbodyBag c : crossbodyBagList) {
            System.out.println("  ID: " + c.getId() +
                    " | strap Adjustability: " + c.isStrapAdjustability() +
                    " |  number Of Pockets: " + c.getNumberOfPockets() +
                    " | dimensions : " + c.getDimensions());
        }
    }

    public static boolean isBagIdExists(int id) {
        for (CrossbodyBag bag : crossbodyBagList) {
            if (bag.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
}


