import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BagDriver {
    public static List<Bag> BagList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);
    public static Integer mainMenuOption = 0;

    public static void main(String[] args) {
        while (mainMenuOption != 5) {
            showMainMenu();
            mainMenuOption = scanner.nextInt();
            if (mainMenuOption == 1) {
                addNewItem();
            } else if (mainMenuOption == 2) {
                editItem();
            } else if (mainMenuOption == 3) {
                removeItem();
            } else if (mainMenuOption == 4) {
                displayalItem();
            }

        }
    }

    public static void showMainMenu() {
        System.out.println("===== Item Management Menu =====\n");
        System.out.println("""
                1-Add a New Item
                2-Edit an Existing Item
                3-Remove an Item
                4-Display all Item
                5- Exit
                """);
        System.out.println("==============================");
        System.out.print("Please enter your choice: ");
    }

    public static void addNewItem() {
        System.out.println("Adding Item");
        Bag bag = new Bag();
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
        System.out.println("Enter Brand: ");
        String brand = scanner.nextLine();
        bag.setBrandName(brand);
        System.out.println("Enter the color:  ");
        String color = scanner.nextLine();
        bag.setColor(color);

        System.out.print("Enter Price: ");
        bag.setPrice(scanner.nextDouble());
        scanner.nextLine();
        System.out.println("Select Bag Type (number only ):");
        System.out.println("""
                1. Backpack
                2. Handbag"
                3. Shoulder
                4. Travel
                5. Laptop
                """);
        int typeChoice = scanner.nextInt();
        scanner.nextLine();
        String type = switch (typeChoice) {
            case 1 -> "Backpack";
            case 2 -> "Handbag";
            case 3 -> "Shoulder";
            case 4 -> "Travel";
            case 5 -> "Laptop";
            default -> "Unknown";
        };
        bag.setType(type);

        BagList.add(bag);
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
        for (Bag bag : BagList) {
            if (bag.getId() == idEdit) {
                System.out.println("Which attribute would you like to edit?");
                System.out.println("""
                        1 - Brand
                        2 - Color
                        3 - Price
                        4 - Cancel
                        """);
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1 -> {
                        System.out.println("Enter new name of brand");
                        bag.setBrandName(scanner.nextLine());
                        System.out.println("Brand updated successfully.");
                    }
                    case 2 -> {
                        System.out.println("Enter new Color");
                        bag.setColor(scanner.nextLine());
                        System.out.println("Color updated successfully.");
                    }
                    case 3 -> {
                        System.out.println("Enter new Price");
                        bag.setPrice(scanner.nextDouble());
                        scanner.nextLine();
                        System.out.println("Price updated successfully");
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
            for (int i = 0; i < BagList.size(); i++) {
                if (BagList.get(i).getId().equals(userInput)) {
                    BagList.remove(i);
                    System.out.println("Item removed successfully.");
                    return;
                }
            }

        } else {
            System.out.println("Id doesn't exist, Exiting");
        }
    }

    public static void displayalItem() {
        System.out.println("Display All item ");
        for (Bag c : BagList) {
            System.out.println("BrandName: " + c.getBrandName() +
                    " | ID: " + c.getId() +
                    " | Color: " + c.getColor() +
                    " | Price: " + c.getPrice() +
                    " | Type: " + c.getType());
        }
    }

    public static boolean isBagIdExists(int id) {
        for (Bag bag : BagList) {
            if (bag.getId() == id) {
                return true;
            }
        }
        return false;
    }
}
