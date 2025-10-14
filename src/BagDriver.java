import java.util.Scanner;

public class BagDriver {

    public static Scanner scanner = new Scanner(System.in);
    public static Integer mainMenuOption = 0;
   // LaptopSleeve newSleeve = addInput();    save(newSleeve);
    public static void main(String[] args) {
        while (mainMenuOption != 5) {
            showMainMenu();
            mainMenuOption = scanner.nextInt();
            if (mainMenuOption == 1) {
                BagService.addNewItem();
                BagService.save(BagService.addNewItem());
            } else if (mainMenuOption == 2) {
                BagService.editInput();
                BagService.update(BagService.editInput());
            } else if (mainMenuOption == 3) {
                BagService.getIdToRemove();
                BagService.remove(BagService.getIdToRemove());
            } else if (mainMenuOption == 4) {
                BagService.displayalItem();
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


}
