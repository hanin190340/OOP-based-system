import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LaptopBackpackService {

    public static List<LaptopBackpack> LaptopBackpackList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static LaptopBackpack addNewItem() {

        System.out.println("Adding Laptop Backpack");
        LaptopBackpack bag = new LaptopBackpack();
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

        System.out.println("Does it have a dedicated Laptop Compartment? (true/false): ");
        boolean hasDedicated = scanner.nextBoolean();
        scanner.nextLine();
        bag.setDedicatedLaptopCompartment(hasDedicated);
        System.out.println("Does it have a usb Charging Port? (true/false): ");
        boolean hasUsbChargingPort = scanner.nextBoolean();
        scanner.nextLine();
        bag.setUsbChargingPort(hasUsbChargingPort);
        System.out.println("Enter the weight Distribution System :  ");
        String weight = scanner.nextLine();
        bag.setWeightDistributionSystem(weight);

       return bag;
    }
    public static void save (LaptopBackpack laptopBackpack){
        LaptopBackpackList.add(laptopBackpack);
        System.out.println("Laptop Backpack Bag  added successfully!\n");
    }

    public static LaptopBackpack editInput() {
        System.out.println("Enter the ID of the bag to edit:");
        Integer idEdit = scanner.nextInt();
        scanner.nextLine();

        while (idEdit == null || idEdit < 0 || !isBagIdExists(idEdit)) {
            System.out.println("The Item id is not found !! ,Please enter a valid ID: ");
            idEdit = scanner.nextInt();
            scanner.nextLine();
        }

        for (LaptopBackpack bag : LaptopBackpackList) {
            if (bag.getId().equals(idEdit)) {
                System.out.println("Which attribute would you like to edit?");
                System.out.println("""
                    1 - dedicated Laptop Compartment
                    2 - usb Charging Port
                    3 - weight Distribution System
                    4 - Cancel
                    """);
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1 -> {
                        System.out.println("Enter new Does it have a dedicated Laptop Compartment? (true/false): ");
                        bag.setDedicatedLaptopCompartment(scanner.nextBoolean());
                        scanner.nextLine(); // consume newline
                        System.out.println("dedicated Laptop Compartment updated successfully.");
                    }
                    case 2 -> {
                        System.out.println("Enter new Does it have a usb Charging Port? (true/false): ");
                        bag.setUsbChargingPort(scanner.nextBoolean());
                        scanner.nextLine();
                        System.out.println("usb Charging Port updated successfully.");
                    }
                    case 3 -> {
                        System.out.println("Enter new weight Distribution System:");
                        bag.setWeightDistributionSystem(scanner.nextLine());
                        System.out.println("weight Distribution System updated successfully.");
                    }
                    case 4 -> System.out.println("Edit cancelled.");
                    default -> System.out.println("Invalid choice. No changes made.");
                }
                return bag; // return the edited object
            }
        }

        return null; // if not found
    }
    public static void update(LaptopBackpack updatedBackpack) {
        if (updatedBackpack == null) {
            System.out.println("No updates to save.");
            return;
        }

        for (LaptopBackpack bag : LaptopBackpackList) {
            if (bag.equals(updatedBackpack)) {
                System.out.println("Laptop Backpack update completed.");
                return;
            }
        }

        System.out.println("Updated Laptop Backpack not found in list.");
    }


    public static Integer getLaptopBackpackIdToRemove() {
        if (LaptopBackpackList.isEmpty()) {
            System.out.println("No Laptop Backpacks available to remove.");
            return null;
        }

        System.out.print("Enter the ID of the Laptop Backpack to remove: ");
        Integer userInput = scanner.nextInt();
        scanner.nextLine(); // Consume leftover newline
        return userInput;
    }
    public static void remove(Integer userInput) {
        if (userInput == null || userInput < 0) {
            System.out.println("Invalid input");
            return;
        }

        if (isBagIdExists(userInput)) {
            for (int i = 0; i < LaptopBackpackList.size(); i++) {
                if (LaptopBackpackList.get(i).getId().equals(userInput)) {
                    LaptopBackpackList.remove(i);
                    System.out.println("Laptop Backpack removed successfully.");
                    return;
                }
            }
        } else {
            System.out.println("Id doesn't exist, Exiting");
        }
    }


    public static void displayAllItem() {
        System.out.println("Display All item ");
        for (LaptopBackpack c : LaptopBackpackList) {
            System.out.println("  ID: " + c.getId() +
                    " | have a dedicated Laptop Compartment " + c.isDedicatedLaptopCompartment() +
                    " |  have usb Charging Port : " + c.isUsbChargingPort() +
                    " | weight Distribution System : " + c.getWeightDistributionSystem());
        }
    }


    public static boolean isBagIdExists(int id) {
        for (LaptopBackpack bag : LaptopBackpackList) {
            if (bag.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
}



