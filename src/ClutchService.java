import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ClutchService {

        public static List<Clutch> clutchList = new ArrayList<>();
        public static Scanner scanner = new Scanner(System.in);
        public static Clutch addNewItem() {
            System.out.println("Adding Clutch Bag ");
            Clutch bag = new Clutch();
            System.out.println("Enter the ID where you want to add the Clutch Bag:");
            Integer id = scanner.nextInt();
            scanner.nextLine();
            while (id == null || id < 0 || isBagIdExists(id)) {
                System.out.println("This ID already exists. Please enter a different ID.");
                System.out.println("Enter  Clutch Bag ID: ");
                id = scanner.nextInt();
                scanner.nextLine();
            }
            bag.setId(id);
            System.out.println("Enter internal Capacity: ");
            String internalCapacity = scanner.nextLine();
            bag.setInternalCapacity(internalCapacity);
            System.out.println("Does it evening Wear Suitability ? (true/false): ");
            boolean hasWear = scanner.nextBoolean();
            scanner.nextLine();
            bag.setEveningWearSuitability(hasWear);
            System.out.println("Does it optional Chain Strap? (true/false): ");
            boolean optional  = scanner.nextBoolean();
            scanner.nextLine();
            bag.setOptionalChainStrap(optional);

            return bag;
        }
    public static void save(Clutch clutch ){
        clutchList.add(clutch);
        System.out.println(" Clutch Bag added successfully!\n");
    }


    public static Clutch editInput() {
        System.out.println("Enter the ID of the bag to edit:");
        Integer idEdit = scanner.nextInt();
        scanner.nextLine();

        while (idEdit == null || idEdit < 0 || !isBagIdExists(idEdit)) {
            System.out.println("The Item ID is not found! Please enter a valid ID:");
            idEdit = scanner.nextInt();
            scanner.nextLine();
        }

        for (Clutch bag : clutchList) {
            if (bag.getId().equals(idEdit)) {
                System.out.println("Which attribute would you like to edit?");
                System.out.println("""
                1 - internal Capacity
                2 - evening Wear Suitability?
                3 - optional Chain Strap?
                4 - Cancel
            """);
                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> {
                        System.out.println("Enter new internal Capacity:");
                        bag.setInternalCapacity(scanner.nextLine());
                        System.out.println("Capacity updated successfully.");
                    }
                    case 2 -> {
                        System.out.println("Enter new evening Wear Suitability (true/false):");
                        bag.setEveningWearSuitability(scanner.nextBoolean());
                        scanner.nextLine();
                        System.out.println("Evening Wear Suitability updated successfully.");
                    }
                    case 3 -> {
                        System.out.println("Enter new optional Chain Strap (true/false):");
                        bag.setOptionalChainStrap(scanner.nextBoolean());
                        scanner.nextLine();
                        System.out.println("Optional Chain Strap updated successfully.");
                    }
                    case 4 -> System.out.println("Edit cancelled.");
                    default -> System.out.println("Invalid choice. No changes made.");
                }

                return bag; // edited in-place
            }
        }

        return null;
    }
    public static void update(Clutch updatedClutch) {
        if (updatedClutch == null) {
            System.out.println("No updates to save.");
            return;
        }

        for (int i = 0; i < clutchList.size(); i++) {
            if (clutchList.get(i).getId().equals(updatedClutch.getId())) {
                clutchList.set(i, updatedClutch);
                System.out.println("Clutch updated in list.");
                return;
            }
        }

        System.out.println("Updated Clutch not found in list.");
    }



    public static Integer getClutchIdToRemove() {
        if (clutchList.isEmpty()) {
            System.out.println("No clutch bags available to remove.");
            return null;
        }

        System.out.print("Enter the ID of the Clutch to remove: ");
        Integer id = scanner.nextInt();
        scanner.nextLine(); // consume newline
        return id;
    }

    public static void remove(Integer id) {
        if (id == null || id < 0) {
            System.out.println("Invalid input. No item removed.");
            return;
        }
        if (isBagIdExists(id)) {
            for (int i = 0; i < clutchList.size(); i++) {
                if (clutchList.get(i).getId().equals(id)) {
                    clutchList.remove(i);
                    System.out.println("Item removed successfully.");
                    return;
                }
            }
        } else {
            System.out.println("Id doesn't exist, exiting.");
        }
    }


    public static void displayAllItem() {
            System.out.println("Display All item ");
            for (Clutch c : clutchList) {
                System.out.println("  ID: " + c.getId() +
                        " | evening Wear Suitability: " + c.isEveningWearSuitability() +
                        " | internal Capacity: " + c.getInternalCapacity()+
                        " | optional Chain Strap : " + c.isOptionalChainStrap());
            }
        }

        public static boolean isBagIdExists(int id) {
            for (Clutch bag : clutchList) {
                if (bag.getId().equals(id)) {
                    return true;
                }
            }
            return false;
        }
    }

