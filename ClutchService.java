import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ClutchService {

        public static List<Clutch> clutchList = new ArrayList<>();
        public static Scanner scanner = new Scanner(System.in);
        public static void addNewItem() {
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
            clutchList.add(bag);
            System.out.println(" Clutch Bag added successfully!\n");
        }

        public static void editItem() {
            System.out.println("Enter the ID of the bag to edit:");
            Integer idEdit = scanner.nextInt();
            while (idEdit == null || idEdit < 0 || !isBagIdExists(idEdit)) {
                System.out.println("The Item id is not found !! ,Please enter a valid ID: ");
                idEdit = scanner.nextInt();
                scanner.nextLine();
            }
            for (Clutch bag : clutchList) {
                if (bag.getId().equals(idEdit)) {
                    System.out.println("Which attribute would you like to edit?");
                    System.out.println("""
                        1 - internal Capacity
                        2 - evening Wear Suitability ?
                        3 - optional Chain Strap ?
                        4 - Cancel
                        """);
                    System.out.print("Enter your choice: ");
                    int choice = scanner.nextInt();
                    scanner.nextLine();
                    switch (choice) {
                        case 1 -> {
                            System.out.println("Enter new internal Capacity");
                            bag.setInternalCapacity(scanner.nextLine());
                            System.out.println("capacity updated successfully.");
                        }
                        case 2 -> {
                            System.out.println("Enter new (evening Wear Suitability ? (true/false): ");

                            bag.setEveningWearSuitability(scanner.nextBoolean());
                            scanner.nextLine();
                            System.out.println("evening Wear Suitability updated successfully.");
                        }
                        case 3 -> {
                            System.out.println("Enter new optional Chain Strap (true/false):");
                            bag.setOptionalChainStrap(scanner.nextBoolean());
                            scanner.nextLine();
                            System.out.println("optional Chain Strap updated successfully");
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
                for (int i = 0; i < clutchList.size(); i++) {
                    if (clutchList.get(i).getId().equals(userInput)) {
                        clutchList.remove(i);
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

