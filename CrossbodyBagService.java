import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class CrossbodyBagService {

    public static List<CrossbodyBag> crossbodyBagList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addNewItem() {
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

        crossbodyBagList.add(bag);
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

            }
        }
    }


    public static void removeItem() {
        System.out.println("Choose an ID of a item  to Remove");
        Integer userInput = scanner.nextInt();
        if (userInput == null || userInput < 0) {
            System.out.println("Invalid input");
        } else if (isBagIdExists(userInput)) {
            for (int i = 0; i < crossbodyBagList.size(); i++) {
                if (crossbodyBagList.get(i).getId().equals(userInput)) {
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


