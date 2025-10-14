import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ToteBagService {
    public static List<ToteBag> toteBagList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);


    public static ToteBag addNewItem() {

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

        return bag;
    }

    public static void save(ToteBag toteBag) {
        toteBagList.add(toteBag);
        System.out.println(" tote Bag added successfully!\n");
    }

    public static ToteBag editInput() {
        System.out.println("Enter the ID of the bag to edit:");
        Integer idEdit = scanner.nextInt();
        scanner.nextLine();

        while (idEdit == null || idEdit < 0 || !isBagIdExists(idEdit)) {
            System.out.println("The Item id is not found!! Please enter a valid ID: ");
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
                        String newClosure = scanner.nextLine();
                        bag.setClosureType(newClosure);
                        System.out.println("closure Type updated successfully.");
                    }
                    case 2 -> {
                        System.out.println("Enter new handle Drop Length: ");
                        double newLength = scanner.nextDouble();
                        scanner.nextLine();
                        bag.setHandleDropLength(newLength);
                        System.out.println("handle Drop Length updated successfully.");
                    }
                    case 3 -> {
                        System.out.println("Enter new material");
                        String newMaterial = scanner.nextLine();
                        bag.setMaterial(newMaterial);
                        System.out.println("material updated successfully");
                    }
                    case 4 -> System.out.println("Edit cancelled.");
                    default -> System.out.println("Invalid choice. No changes made.");
                }
                return bag; // return the edited bag
            }
        }

        System.out.println("Bag with given ID not found.");
        return null;
    }


    public static void update(ToteBag updatedBag) {
        if (updatedBag == null) {
            System.out.println("No updates to save.");
            return;
        }

        for (int i = 0; i < toteBagList.size(); i++) {
            if (toteBagList.get(i).getId().equals(updatedBag.getId())) {
                toteBagList.set(i, updatedBag);
                System.out.println("ToteBag updated successfully.");
                return;
            }
        }
        System.out.println("Updated ToteBag not found in list.");
    }


    public static Integer getIdToRemove() {
        System.out.println("Choose an ID of a Tote Bag to Remove:");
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
        for (int i = 0; i < toteBagList.size(); i++) {
            if (toteBagList.get(i).getId().equals(id)) {
                toteBagList.remove(i);
                System.out.println("Tote Bag removed successfully.");
                return;
            }
        }
        System.out.println("ID not found. Nothing was removed.");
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





