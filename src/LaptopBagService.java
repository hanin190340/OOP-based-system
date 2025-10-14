import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LaptopBagService {
    public static List<LaptopBag> listOfLatopBag = new ArrayList<>();
    public static Scanner scanner = new Scanner(System.in);

    public static LaptopBag addNewLaptopBag() {
        System.out.println("Adding Item");
        LaptopBag laptopBag = new LaptopBag();
        System.out.println("Enter the ID where you want to add the Bag:");
        Integer id = scanner.nextInt();
        scanner.nextLine();
        while (id == null || id < 0 || isBagIdExists(id)) {
            System.out.println("This ID already exists. Please enter a different ID.");
            System.out.println("Enter LaptopBag ID: ");
            id = scanner.nextInt();
            scanner.nextLine();
        }
        laptopBag.setId(id);
        System.out.println("Enter the Size where you want to add the  laptop Bag:");
        String size = scanner.nextLine();
        laptopBag.setLaptopSize(size);
        System.out.println("Does it have a USB port? (true/false): ");
        boolean hasUsb = scanner.nextBoolean();
        scanner.nextLine();
        laptopBag.setHasUsbPort(hasUsb);

        return laptopBag;
    }
public static void save (LaptopBag laptopBag){
    listOfLatopBag.add(laptopBag);
    System.out.println("done save ");
}
    public static LaptopBag editInput() {
        if (listOfLatopBag.isEmpty()) {
            System.out.println("No laptop bags found.");
            return null;
        }

        System.out.println("Enter the ID of the Laptop bag to edit:");
        Integer idEdit = scanner.nextInt();
        while (idEdit == null || idEdit < 0 || !isBagIdExists(idEdit)) {
            System.out.println("The Item id is not found !! ,Please enter a valid ID: ");
            idEdit = scanner.nextInt();
            scanner.nextLine();
        }

        for (LaptopBag bag : listOfLatopBag) {
            if (bag.getId().equals(idEdit)) {
                System.out.println("What would you like to edit?");
                System.out.println("1 - Laptop Size");
                System.out.println("2 - Has USB Port");

                System.out.print("Enter your choice: ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> {
                        System.out.print("Enter new laptop size: ");
                        bag.setLaptopSize(scanner.nextLine());
                        System.out.println("Laptop size updated.");
                    }
                    case 2 -> {
                        System.out.print("Does it have a USB port? (true/false): ");
                        boolean hasUsb = scanner.nextBoolean();
                        scanner.nextLine();
                        bag.setHasUsbPort(hasUsb);
                        System.out.println("USB port info updated.");
                    }
                    default -> System.out.println("Invalid choice. No changes made.");
                }

                return bag; // Return the edited bag
            }
        }

        return null;
    }
    public static void update(LaptopBag updatedLaptopBag) {
        if (updatedLaptopBag == null) {
            System.out.println("No updates to save.");
            return;
        }

        for (int i = 0; i < listOfLatopBag.size(); i++) {
            if (listOfLatopBag.get(i).getId().equals(updatedLaptopBag.getId())) {
                listOfLatopBag.set(i, updatedLaptopBag);
                System.out.println("Laptop bag updated successfully.");
                return;
            }
        }

        System.out.println("Updated laptop bag not found in list.");
    }

    public static Integer getIdToRemove() {
        System.out.println("Choose an ID of an item to remove:");
        Integer userInput = scanner.nextInt();
        scanner.nextLine();

        while (userInput == null || userInput < 0 || !isBagIdExists(userInput)) {
            System.out.println("Invalid or non-existing ID! Please enter a valid ID: ");
            userInput = scanner.nextInt();
            scanner.nextLine();
        }

        return userInput;
    }
    public static void remove(Integer id) {
        for (int i = 0; i < listOfLatopBag.size(); i++) {
            if (listOfLatopBag.get(i).getId().equals(id)) {
                listOfLatopBag.remove(i);
                System.out.println("Item removed successfully.");
                return;
            }
        }

        System.out.println("ID not found. Nothing was removed.");
    }



    public static void displayAllLaptopBags() {
        System.out.println("Display All LatopBag ");
        if (listOfLatopBag.isEmpty()) {
            System.out.println("No laptop bags found.");
        } else {
            for (LaptopBag bag : listOfLatopBag) {
                System.out.println(" ID: " + bag.getId() +
                        " | size: " + bag.getLaptopSize() +
                        " | Has USB port : " + bag.isHasUsbPort());
            }
        }
    }

    public static boolean isBagIdExists(int id) {
        for (LaptopBag bag : listOfLatopBag) {
            if (bag.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }


}
