import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continueCalculation = true;

        System.out.println("Simple Calculator");
        System.out.println("Operations: +  -  *  /");
        System.out.println("Type 'exit' to quit.\n");

        while (continueCalculation) {
            System.out.print("Enter first number: ");
            double num1 = scanner.nextDouble();

            System.out.print("Enter operation (+, -, *, /): ");
            String operator = scanner.next();

            System.out.print("Enter second number: ");
            double num2 = scanner.nextDouble();

            double result = 0;
            boolean validOperation = true;

            switch (operator) {
                case "+":
                    result = num1 + num2;
                    break;

                case "-":
                    result = num1 - num2;
                    break;

                case "*":
                    result = num1 * num2;
                    break;

                case "/":
                    if (num2 != 0) {
                        result = num1 / num2;
                    } else {
                        System.out.println("Error: Cannot divide by zero.");
                        validOperation = false;
                    }
                    break;

                default:
                    System.out.println("Invalid operation.");
                    validOperation = false;
            }

            if (validOperation) {
                System.out.println("Result: " + result);
            }

            System.out.print("\nDo you want to perform another calculation? (yes/no): ");
            String userChoice = scanner.next();

            if (userChoice.equalsIgnoreCase("no") || userChoice.equalsIgnoreCase("exit")) {
                continueCalculation = false;
                System.out.println("Calculator exited.");
            }
            System.out.println(); // For spacing
        }

        scanner.close();
    }
}
