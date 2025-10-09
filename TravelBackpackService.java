import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class TravelBackpackService {
    public static List <TravelBackpack> travelBackpackList = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);
    public static void addNewItem() {
        System.out.println("Adding Item");
        TravelBackpack bag = new TravelBackpack();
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
        System.out.println("Enter capacity in liters: ");
        int capacity = scanner.nextInt();
        bag.setCapacityInLiters(capacity);
        scanner.nextLine();
        System.out.println("Does it have a water resistance ? (true/false): ");
        boolean haswaterresistance = scanner.nextBoolean();
        scanner.nextLine();
        bag.setHasWaterResistance(haswaterresistance);

        System.out.println("Enter the number of Compartments in bag :  ");
        int Compartments = scanner.nextInt();
        scanner.nextLine();
        bag.setNumberOfCompartments(Compartments);

        travelBackpackList.add(bag);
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
        for (TravelBackpack bag : travelBackpackList) {
            if (bag.getId() == idEdit) {
                System.out.println("Which attribute would you like to edit?");
                System.out.println("""
                        1 - capacity in liters
                        2 - water resistance
                        3 - number of Compartments
                        4 - Cancel
                        """);
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();
                switch (choice) {
                    case 1 -> {
                        System.out.println("Enter new capacity in liters");
                        bag.setCapacityInLiters(scanner.nextInt());
                        System.out.println("capacity updated successfully.");
                    }
                    case 2 -> {
                        System.out.println("Enter new (Does it have a water resistance ? (true/false): ");

                        bag.setHasWaterResistance(scanner.nextBoolean());
                        scanner.nextLine();
                        System.out.println("water resistance updated successfully.");
                    }
                    case 3 -> {
                        System.out.println("Enter new number  Compartments");
                        bag.setNumberOfCompartments(scanner.nextInt());
                        scanner.nextLine();
                        System.out.println("Compartments updated successfully");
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
            for (int i = 0; i < travelBackpackList.size(); i++) {
                if (travelBackpackList.get(i).getId().equals(userInput)) {
                    travelBackpackList.remove(i);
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
        for (TravelBackpack c :travelBackpackList) {
            System.out.println("  ID: " + c.getId() +
                    " | water resistance: " + c.isHasWaterResistance() +
                    " | Compartments: " + c.getNumberOfCompartments()+
                    " | capacity : " + c.getCapacityInLiters());
        }
    }

    public static boolean isBagIdExists(int id) {
        for (TravelBackpack bag : travelBackpackList) {
            if (bag.getId() == id) {
                return true;
            }
        }
        return false;
    }
}
