import java.util.Scanner;


public class MainDriver {
    public static ScientificCalculator calculator = new ScientificCalculator();
    public static Scanner scanner = new Scanner(System.in);
    public static Integer mainMenuOption = 0;

    public static void main(String[] args) {
        while (mainMenuOption != 13) {
            showMainMenu();
            mainMenuOption = scanner.nextInt();

            if (mainMenuOption == 1) {
                performAddition();
            } else if (mainMenuOption == 2) {
                performSubtraction();
            } else if (mainMenuOption == 3) {
                performMultiplication();
            } else if (mainMenuOption == 4) {
                performDivision();
            } else if (mainMenuOption == 5) {
                performPower();
            } else if (mainMenuOption == 6) {
                performSquareRoot();
            } else if (mainMenuOption == 7) {
                performSine();
            } else if (mainMenuOption == 8) {
                performCosine();
            } else if (mainMenuOption == 9) {
                performtangent();
            } else if (mainMenuOption == 10) {
                performLogarithm();
            } else if (mainMenuOption == 11) {
                performNaturalLog();
            } else if (mainMenuOption == 12) {
                displayLastResult();
            }
        }
    }

    public static void showMainMenu() {
        System.out.println("===== Scientific Calculator Menu =====\n");
        System.out.println("""
                1. Add
                2. Subtract
                3. Multiply
                4. Divide
                5. Power
                6. Square Root
                7. Sine
                8. Cosine
                9. Tangent
                10. Logarithm (base 10)
                11. Natural Log (ln)
                12. Show Last Result
                13. Exit
                """);
        System.out.println("==============================");
        System.out.print("Please enter your choice: ");
    }

    public static void performAddition() {
        System.out.println("Enter the first number : ");
        double a = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter the second number : ");
        double b = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("first + second :" + calculator.add(a, b));

    }

    public static void performSubtraction() {
        System.out.println("Enter the first number : ");
        double a = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter the second number : ");
        double b = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("first - second :" + calculator.subtract(a, b));
    }

    public static void performMultiplication() {
        System.out.println("Enter the first number : ");
        double a = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter the second number : ");
        double b = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("first * second :" + calculator.multiply(a, b));

    }

    public static void performDivision() {
        System.out.println("Enter the first number : ");
        double a = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter the second number : ");
        double b = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("first / second :" + calculator.divide(a, b));
    }

    public static void performPower() {
        System.out.println("Enter the base number  : ");
        double a = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Enter the exponent  number : ");
        double b = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("bese power exponent :" + calculator.power(a, b));
    }

    public static void performSquareRoot() {
        System.out.println("Enter the  number : ");
        double a = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("SquareRoot of the number :" + a + " =  " + calculator.squareRoot(a));
    }

    public static void performSine() {
        System.out.println("Enter the angle In Degrees : ");
        double a = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("it is equals :" + calculator.sine(a));
    }

    public static void performCosine() {
        System.out.println("Enter the angle In Degrees : ");
        double a = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("it is equals :" + calculator.cosine(a));
    }

    public static void performtangent() {
        System.out.println("Enter the angle In Degrees : ");
        double a = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("it is equals : :" + calculator.tangent(a));
    }

    public static void performLogarithm() {
        System.out.println("Enter the value  number : ");
        double a = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("it is equals  :" + calculator.logarithm(a));
    }

    public static void performNaturalLog() {
        System.out.println("Enter the value number : ");
        double a = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("it is equals  :" + calculator.naturalLog(a));
    }

    public static void displayLastResult() {
        System.out.println("Last Result is " + calculator.getLastResult());
    }


}
