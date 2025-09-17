import java.util.Scanner;

interface add {
    void addition(int a, int b);
}

class AdditionImpl implements add {
    @Override
    public void addition(int a, int b) {
        System.out.println("Addition: " + (a + b));
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = scanner.nextInt();
        System.out.print("Enter second number: ");
        int num2 = scanner.nextInt();

        add addition = new AdditionImpl();
        addition.addition(num1, num2);

        // Exception handling demonstration
        try {
            int result = 10 / 0; // This will throw ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        } catch (Exception e) {
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            System.out.println("Execution completed.");
        }
    }
}