import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BagService {
    public static List<Bag> BagList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static Bag addNewItem() {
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

      return bag;
    }
    public static void save (Bag bag){
        BagList.add(bag);
        System.out.println("Bag added successfully!\n");
    }

    public static Bag editInput() {
        System.out.println("Enter the ID of the bag to edit:");
        Integer idEdit = scanner.nextInt();
        scanner.nextLine();

        while (idEdit == null || idEdit < 0 || !isBagIdExists(idEdit)) {
            System.out.println("The Item id is not found !! ,Please enter a valid ID: ");
            idEdit = scanner.nextInt();
            scanner.nextLine();
        }

        Bag selectedBag = null;
        for (Bag bag : BagList) {
            if (bag.getId().equals(idEdit)) {
                selectedBag = bag;
                break;
            }
        }

        if (selectedBag == null) {
            System.out.println("Bag not found.");
            return null;
        }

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
                String newBrand = scanner.nextLine();
                selectedBag.setBrandName(newBrand);
                System.out.println("Brand updated successfully.");
            }
            case 2 -> {
                System.out.println("Enter new Color");
                String newColor = scanner.nextLine();
                selectedBag.setColor(newColor);
                System.out.println("Color updated successfully.");
            }
            case 3 -> {
                System.out.println("Enter new Price");
                double newPrice = scanner.nextDouble();
                scanner.nextLine();
                selectedBag.setPrice(newPrice);
                System.out.println("Price updated successfully");
            }
            case 4 -> System.out.println("Edit cancelled.");
            default -> System.out.println("Invalid choice. No changes made.");
        }

        return selectedBag;
    }
    public static void update(Bag updatedBag) {
        if (updatedBag == null) {
            System.out.println("No updates to save.");
            return;
        }

        for (int i = 0; i < BagList.size(); i++) {
            if (BagList.get(i).getId().equals(updatedBag.getId())) {
                BagList.set(i, updatedBag);
                System.out.println("Bag updated successfully.");
                return;
            }
        }

        System.out.println("Updated bag not found in list.");
    }

    public static Integer getIdToRemove() {
        System.out.println("Choose an ID of an item to Remove:");
        Integer userInput = scanner.nextInt();
        scanner.nextLine();

        if (userInput == null || userInput < 0) {
            System.out.println("Invalid input");
            return null;
        }
        if (!isBagIdExists(userInput)) {
            System.out.println("Id doesn't exist, Exiting");
            return null;
        }
        return userInput;
    }
    public static void remove(Integer id) {
        if (id == null) {
            System.out.println("No valid ID provided. Nothing removed.");
            return;
        }
        for (int i = 0; i < BagList.size(); i++) {
            if (BagList.get(i).getId().equals(id)) {
                BagList.remove(i);
                System.out.println("Item removed successfully.");
                return;
            }
        }
        System.out.println("Item with given ID not found.");
    }


    public static void displayalItem() {
        System.out.println("Display All item ");
        for (Bag c : BagList) {
            System.out.println("BrandName: " + c.getBrandName() +
                    " | ID: " + c.getId() +
                    " | Color: " + c.getColor() +
                    " | Price: " + c.getPrice() );

        }
    }

    public static boolean isBagIdExists(int id) {
        for (Bag bag : BagList) {
            if (bag.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
}
