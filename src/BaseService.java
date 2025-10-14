import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

public class BaseService {
    public static Scanner scanner = new Scanner(System.in);
    public static List<BaseEntity> baseEntityList = new ArrayList<>();

    public static BaseEntity addBase() {
        BaseEntity baseEntity = new BaseEntity();
        System.out.println("Enter the id :");
        Integer id = scanner.nextInt();
        scanner.nextLine();
        while (id == null || id < 0 || isIdExists(id)) {
            System.out.println("This ID already exists. Please enter a different ID.");
            System.out.println("Enter ID: ");
            id = scanner.nextInt();
            scanner.nextLine();
        }
        baseEntity.setId(id);

        baseEntity.setCreatedDate(new Date().toString());
        return baseEntity;
    }

    public static void save(BaseEntity baseEntity) {
        baseEntityList.add(baseEntity);
        System.out.println("BaseEntity added successfully.");
    }

    public static Integer getIdForEdit() {
        System.out.println("Enter the ID: ");
        Integer id = scanner.nextInt();
        scanner.nextLine();
        while (id == null || id < 0 || !isIdExists(id)) {
            System.out.println("The ID is not found! Please enter a valid ID: ");
            id = scanner.nextInt();
            scanner.nextLine();
        }
        return id;
    }

    public static void update(Integer id) {
        for (BaseEntity b : baseEntityList) {
            if (b.getId().equals(id)) {
                b.setUpdatedDate(new Date().toString());
                System.out.println("Updated date set successfully.");
                return;
            }
        }
        System.out.println("ID not found. No update performed.");
    }

    public static Integer getIdToRemove() {
        System.out.println("Enter the ID: ");
        Integer id = scanner.nextInt();
        scanner.nextLine();
        while (id == null || id < 0 || !isIdExists(id)) {
            System.out.println("The ID is not found! Please enter a valid ID: ");
            id = scanner.nextInt();
            scanner.nextLine();
        }
        return id;
    }

    public static void remove(Integer id) {
        for (int i = 0; i < baseEntityList.size(); i++) {
            if (baseEntityList.get(i).getId().equals(id)) {
                baseEntityList.remove(i);
                System.out.println("Item removed successfully.");
                return;
            }
        }
        System.out.println("ID not found. Nothing was removed.");
    }

    public static void showAllBaseModel() {
        System.out.println("Showing all base models...");

        if (baseEntityList.isEmpty()) {
            System.out.println("No base models found.");
            return;
        }
        for (BaseEntity b : baseEntityList) {
            System.out.println("-------------------------------------------------");
            System.out.println("ID            : " + b.getId());
            System.out.println("Created Date  : " + b.getCreatedDate());
            if (b.getUpdatedDate() != null) {
                System.out.println("Updated Date  : " + b.getUpdatedDate());
            } else {
                System.out.println("Not updated yet");
            }
        }
        System.out.println("-------------------------------------------------");
    }

    public static boolean isIdExists(int id) {
        for (BaseEntity b : baseEntityList) {
            if (b.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }
}
