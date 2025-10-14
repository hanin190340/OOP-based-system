import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LaptopBriefcaseService {
    public static List<LaptopBriefcase> LaptopBriefcaseList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static LaptopBriefcase addNewItem() {

        System.out.println("Adding Laptop Briefcase");
        LaptopBriefcase bag = new LaptopBriefcase();
        System.out.println("Enter the ID where you want to add the Laptop  Briefcase: ");
        Integer id = scanner.nextInt();
        scanner.nextLine();
        while (id == null || id < 0 || isBagIdExists(id)) {
            System.out.println("This ID already exists. Please enter a different ID.");
            System.out.println("Enter Bag ID: ");
            id = scanner.nextInt();
            scanner.nextLine();
        }
        bag.setId(id);
        System.out.println("Enter  strap Type: ");
        String strapType = scanner.nextLine();
        bag.setStrapType(strapType);
        System.out.println(" Enter  number Of Compartments :  ");
        int nums = scanner.nextInt();
        scanner.nextLine();
        bag.setNumberOfCompartments(nums);
        System.out.println("Enter the material in Laptop Sleeve :  ");
        String material = scanner.nextLine();
        bag.setMaterial(material);
        return bag;
    }
    public static void save (LaptopBriefcase laptopBriefcase){
        LaptopBriefcaseList.add(laptopBriefcase);
        System.out.println(" Laptop Briefcase Bag added successfully!\n");
    }

    public static LaptopBriefcase editInput() {
        System.out.println("Enter the ID of the bag to edit:");
        Integer idEdit = scanner.nextInt();
        scanner.nextLine(); // consume newline

        while (idEdit == null || idEdit < 0 || !isBagIdExists(idEdit)) {
            System.out.println("The Item id is not found !! ,Please enter a valid ID: ");
            idEdit = scanner.nextInt();
            scanner.nextLine();
        }

        for (LaptopBriefcase bag : LaptopBriefcaseList) {
            if (bag.getId().equals(idEdit)) {
                System.out.println("Which attribute would you like to edit?");
                System.out.println("""
                    1 - number Of Compartments
                    2 - strap Type
                    3 - material
                    4 - Cancel
                    """);
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> {
                        System.out.println("Enter new number Of Compartments:");
                        bag.setNumberOfCompartments(scanner.nextInt());
                        scanner.nextLine();
                        System.out.println("number Of Compartments updated successfully.");
                    }
                    case 2 -> {
                        System.out.println("Enter new strap Type:");
                        bag.setStrapType(scanner.nextLine());
                        System.out.println("strap Type updated successfully.");
                    }
                    case 3 -> {
                        System.out.println("Enter new material:");
                        bag.setMaterial(scanner.nextLine());
                        System.out.println("material updated successfully.");
                    }
                    case 4 -> System.out.println("Edit cancelled.");
                    default -> System.out.println("Invalid choice. No changes made.");
                }

                return bag;
            }
        }

        return null;
    }
    public static void update(LaptopBriefcase updatedBriefcase) {
        if (updatedBriefcase == null) {
            System.out.println("No updates to save.");
            return;
        }

        for (LaptopBriefcase bag : LaptopBriefcaseList) {
            if (bag.equals(updatedBriefcase)) {
                System.out.println("LaptopBriefcase update completed.");
                return;
            }
        }

        System.out.println("Updated LaptopBriefcase not found in list.");
    }



    public static Integer removeInput() {
        System.out.println("Choose an ID of a LaptopBriefcase to Remove:");
        Integer userInput = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return userInput;
    }
    public static void remove(Integer userInput) {
        if (userInput == null || userInput < 0) {
            System.out.println("Invalid input");
            return;
        }

        if (isBagIdExists(userInput)) {
            for (int i = 0; i < LaptopBriefcaseList.size(); i++) {
                if (LaptopBriefcaseList.get(i).getId().equals(userInput)) {
                    LaptopBriefcaseList.remove(i);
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
        for (LaptopBriefcase c : LaptopBriefcaseList) {
            System.out.println("  ID: " + c.getId() +
                    " |  number Of Compartments " + c.getNumberOfCompartments() +
                    " | strap Type: " + c.getStrapType() +
                    " | material : " + c.getMaterial());
        }
    }

    public static boolean isBagIdExists(int id) {
        for (LaptopBriefcase bag : LaptopBriefcaseList) {
            if (bag.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
}



