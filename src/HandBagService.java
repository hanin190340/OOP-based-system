import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class HandBagService {
     public static List<HandBag> handBagList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static HandBag addNewItem() {
        System.out.println("Adding Item");
        HandBag bag = new HandBag();
        System.out.println("Enter the ID where you want to add the Hand Bag:");
        Integer id = scanner.nextInt();
        scanner.nextLine();
        while (id == null || id < 0 || isBagIdExists(id)) {
            System.out.println("This ID already exists. Please enter a different ID.");
            System.out.println("Enter Bag ID: ");
            id = scanner.nextInt();
            scanner.nextLine();
        }
        bag.setId(id);
        System.out.println("Enter material: ");
        String material = scanner.nextLine();
        bag.setMaterial(material);

        System.out.println("Select Bag size(number only ):");
        System.out.println("""
                1. Small
                2. Medium
                3. Large
                """);
        int sizeChoice = scanner.nextInt();
        scanner.nextLine();
        String size = switch (sizeChoice) {
            case 1 -> "Small";
            case 2 -> "Medium";
            case 3 -> "Large";
            default -> "Unknown";
        };
        bag.setSize(size);

       return bag;
    }
    public static void save (HandBag handBag){
        handBagList.add(handBag);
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
        for (HandBag bag : handBagList) {
            if (bag.getId().equals(idEdit)) {
                System.out.println("Which attribute would you like to edit?");
                System.out.println("""
                        1 - Material
                        2 - Size
                        3 - Cancel
                        """);
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1 -> {
                        System.out.println("Enter new name of material");
                        bag.setMaterial(scanner.nextLine());
                        System.out.println("Material updated successfully.");
                    }
                    case 2 -> {
                        System.out.println("Enter new Size (Small ,Medium ,Large ,Unknown)");
                        String size = scanner.nextLine();
                        if (size.equalsIgnoreCase("Small") || size.equalsIgnoreCase("Medium") ||
                                size.equalsIgnoreCase("Large") ||
                                size.equalsIgnoreCase("Unknown")) {
                            bag.setSize(size);
                            System.out.println("Size updated successfully.");
                        } else {
                            System.out.println("Invalid size. No changes made.");
                        }
                    }
                    case 3 -> System.out.println("Edit cancelled.");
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
            for (int i = 0; i < handBagList.size(); i++) {
                if (handBagList.get(i).getId().equals(userInput)) {
                    handBagList.remove(i);
                    System.out.println("Item removed successfully.");
                    return;
                }
            }

        } else {
            System.out.println("Id doesn't exist, Exiting");
        }
    }

    public static void displayAllItems() {
        System.out.println("Display All item ");
        for (HandBag c : handBagList) {
            System.out.println("  ID: " + c.getId() +
                    " | size : " + c.getSize() +
                    " | material: " + c.getMaterial() );
        }
    }
    public static boolean isBagIdExists(int id) {
        for (HandBag bag : handBagList) {
            if (bag.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
}
