import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LaptopSleeveService {

    public static List<LaptopSleeve> LaptopSleeveList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static LaptopSleeve addNewItem() {
        System.out.println("Adding Laptop Sleeve");
        LaptopSleeve bag = new LaptopSleeve();
        System.out.println("Enter the ID where you want to add the Laptop Sleeve: ");
        Integer id = scanner.nextInt();
        scanner.nextLine();
        while (id == null || id < 0 || isBagIdExists(id)) {
            System.out.println("This ID already exists. Please enter a different ID.");
            System.out.println("Enter Bag ID: ");
            id = scanner.nextInt();
            scanner.nextLine();
        }
        bag.setId(id);
        System.out.println("Enter Padded Lining Type: ");
        String padded = scanner.nextLine();
        bag.setPaddedLiningType(padded);
        System.out.println(" Enter compatible Laptop Size :  ");
        double size = scanner.nextDouble();
        scanner.nextLine();
        bag.setCompatibleLaptopSize(size);
        System.out.println("Enter the material in Laptop Sleeve :  ");
        String material = scanner.nextLine();
        bag.setMaterial(material);


        return bag;
    }

    public static void save(LaptopSleeve laptopSleeve) {
        LaptopSleeveList.add(laptopSleeve);
        System.out.println(" Laptop Sleeve Bag added successfully!\n");
    }

    // This method handles user input & editing the object itself
    public static LaptopSleeve editInput() {
        if (LaptopSleeveList.isEmpty()) {
            System.out.println("No laptop sleeves available to edit.");
            return null;
        }

        System.out.println("Enter the ID of the LaptopSleeve to edit:");
        Integer idEdit = scanner.nextInt();
        scanner.nextLine();

        while (idEdit == null || idEdit < 0 || !isBagIdExists(idEdit)) {
            System.out.println("The Item id is not found !! ,Please enter a valid ID: ");
            idEdit = scanner.nextInt();
            scanner.nextLine();
        }

        LaptopSleeve bagToEdit = null;
        for (LaptopSleeve bag : LaptopSleeveList) {
            if (bag.getId().equals(idEdit)) {
                bagToEdit = bag;
                break;
            }
        }

        if (bagToEdit == null) {
            System.out.println("LaptopSleeve not found.");
            return null;
        }

        System.out.println("Which attribute would you like to edit?");
        System.out.println("""
                1 - Padded Lining Type
                2 - Compatible Laptop Size
                3 - Material
                4 - Cancel
                """);
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        switch (choice) {
            case 1 -> {
                System.out.println("Enter new Padded Lining Type:");
                bagToEdit.setPaddedLiningType(scanner.nextLine());
                System.out.println("Padded Lining Type updated successfully.");
            }
            case 2 -> {
                System.out.println("Enter new Compatible Laptop Size:");
                bagToEdit.setCompatibleLaptopSize(scanner.nextInt());
                scanner.nextLine();
                System.out.println("Compatible Laptop Size updated successfully.");
            }
            case 3 -> {
                System.out.println("Enter new Material:");
                bagToEdit.setMaterial(scanner.nextLine());
                System.out.println("Material updated successfully.");
            }
            case 4 -> System.out.println("Edit cancelled.");
            default -> System.out.println("Invalid choice. No changes made.");
        }

        return bagToEdit;
    }

    public static void update(LaptopSleeve updatedLaptopSleeve) {
        if (updatedLaptopSleeve == null) {
            System.out.println("No updates to save.");
            return;
        }

        for (int i = 0; i < LaptopSleeveList.size(); i++) {
            if (LaptopSleeveList.get(i).getId().equals(updatedLaptopSleeve.getId())) {
                LaptopSleeveList.set(i, updatedLaptopSleeve);
                System.out.println("LaptopSleeve updated successfully.");
                return;
            }
        }

        System.out.println("Updated LaptopSleeve not found in list.");
    }

    public static Integer removeInput() {
        System.out.println("Choose an ID of a LaptopSleeve item to Remove:");
        Integer userInput = scanner.nextInt();
        scanner.nextLine();

        if (userInput == null || userInput < 0) {
            System.out.println("Invalid input");
            return null;
        } else if (!isBagIdExists(userInput)) {
            System.out.println("Id doesn't exist, Exiting");
            return null;
        }
        return userInput;
    }


    public static void remove(Integer idToRemove) {
        if (idToRemove == null) {
            System.out.println("No valid ID provided. No item removed.");
            return;
        }

        for (int i = 0; i < LaptopSleeveList.size(); i++) {
            if (LaptopSleeveList.get(i).getId().equals(idToRemove)) {
                LaptopSleeveList.remove(i);
                System.out.println("Item removed successfully.");
                return;
            }
        }

        System.out.println("Item with the given ID was not found in the list.");
    }


    public static void displayAllItem() {
        System.out.println("Display All item ");
        for (LaptopSleeve c : LaptopSleeveList) {
            System.out.println("  ID: " + c.getId() +
                    " | Padded Lining Type " + c.getPaddedLiningType() +
                    " | compatible Laptop Size: " + c.compatibleLaptopSize +
                    " | material : " + c.getMaterial());
        }
    }

    public static boolean isBagIdExists(int id) {
        for (LaptopSleeve bag : LaptopSleeveList) {
            if (bag.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
}


