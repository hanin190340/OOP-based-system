import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ToteBagService {
    public static List<ToteBag> toteBagList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);


    public static void addNewItem() {

        System.out.println("Adding HandBag Tote");
        ToteBag bag = new ToteBag();
        System.out.println("Enter the ID where you want to add the ToteBag: ");
        Integer id = scanner.nextInt();
        scanner.nextLine();
        while (id == null || id < 0 || isBagIdExists(id)) {
            System.out.println("This ID already exists. Please enter a different ID.");
            System.out.println("Enter Bag ID: ");
            id = scanner.nextInt();
            scanner.nextLine();
        }
        bag.setId(id);
        System.out.println("Enter closure Type: ");
        String Type = scanner.nextLine();
        bag.setClosureType(Type);
        System.out.println(" Enter handle Drop Length :  ");
        double Length = scanner.nextDouble();
        scanner.nextLine();
        bag.setHandleDropLength(Length);
        System.out.println("Enter the material in Laptop Sleeve :  ");
        String material = scanner.nextLine();
        bag.setMaterial(material);

        toteBagList.add(bag);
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
        for (ToteBag bag : toteBagList) {
            if (bag.getId().equals(idEdit)) {
                System.out.println("Which attribute would you like to edit?");
                System.out.println("""
                        1 - closure Type
                        2 - handle Drop Length
                        3 - material
                        4 - Cancel
                        """);
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1 -> {
                        System.out.println("Enter new closure Type");
                        bag.setClosureType(scanner.nextLine());
                        System.out.println("closure Type updated successfully.");
                    }
                    case 2 -> {
                        System.out.println("Enter new handle Drop Length: ");

                        bag.setHandleDropLength(scanner.nextDouble());
                        scanner.nextLine();
                        System.out.println("handle Drop Length updated successfully.");
                    }
                    case 3 -> {
                        System.out.println("Enter new material");
                        bag.setMaterial(scanner.nextLine());
                        System.out.println("material updated successfully");
                    }

                    case 4 -> System.out.println("Edit cancelled.");
                    default -> System.out.println("Invalid choice. No changes made.");
                }

            }
        }
    }


    public static void removeItem() {
        System.out.println("Choose an ID of a Laptop Backpack  to Remove");
        Integer userInput = scanner.nextInt();
        if (userInput == null || userInput < 0) {
            System.out.println("Invalid input");
        } else if (isBagIdExists(userInput)) {
            for (int i = 0; i < toteBagList.size(); i++) {
                if (toteBagList.get(i).getId().equals(userInput)) {
                    toteBagList.remove(i);
                    System.out.println("Tote Gag removed successfully.");
                    return;
                }
            }

        } else {
            System.out.println("Id doesn't exist, Exiting");
        }
    }

    public static void displayAllItem() {
        System.out.println("Display All item ");
        for (ToteBag c : toteBagList) {
            System.out.println("  ID: " + c.getId() +
                    " | closure Type : " + c.getClosureType() +
                    " |  handle Drop Length : " + c.getHandleDropLength() +
                    " | material : " + c.getMaterial());
        }
    }


    public static boolean isBagIdExists(int id) {
        for (ToteBag bag : toteBagList) {
            if (bag.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
}





