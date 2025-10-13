import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LaptopSleeveService {

    public static List<LaptopSleeve> LaptopSleeveList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static void addNewItem() {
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

        LaptopSleeveList.add(bag);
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
        for (LaptopSleeve bag : LaptopSleeveList) {
            if (bag.getId().equals(idEdit)) {
                System.out.println("Which attribute would you like to edit?");
                System.out.println("""
                        1 -  Padded Lining Type
                        2 - compatible Laptop Size
                        3 - material
                        4 - Cancel
                        """);
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1 -> {
                        System.out.println("Enter new Padded Lining Type");
                        bag.setPaddedLiningType(scanner.nextLine());
                        System.out.println("Padded Lining Type updated successfully.");
                    }
                    case 2 -> {
                        System.out.println("Enter new compatible Laptop Size: ");

                        bag.setCompatibleLaptopSize(scanner.nextDouble());
                        scanner.nextLine();
                        System.out.println("compatible Laptop Size updated successfully.");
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
        System.out.println("Choose an ID of a item  to Remove");
        Integer userInput = scanner.nextInt();
        if (userInput == null || userInput < 0) {
            System.out.println("Invalid input");
        } else if (isBagIdExists(userInput)) {
            for (int i = 0; i < LaptopSleeveList.size(); i++) {
                if (LaptopSleeveList.get(i).getId().equals(userInput)) {
                    LaptopSleeveList.remove(i);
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
        for (LaptopSleeve c : LaptopSleeveList) {
            System.out.println("  ID: " + c.getId() +
                    " | Padded Lining Type " + c.getPaddedLiningType()+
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


