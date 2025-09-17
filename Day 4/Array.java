package Day_4; // Package names cannot have spaces

public class Array {

    public static void main(String[] args) {
        // Print a message about array declaration and initialization
        System.out.println("---Array Declaration Initialization ---");

        // Declare and initialize arrays
        int[] numbers; // Declaration
        numbers = new int[5]; // Initialization with default values (0)

        int[] scores = new int[3]; // Declaration and initialization

        int[] marks = {85, 54, 67, 76, 80}; // Declaration and initialization with values

        // Print array references (not contents)
        System.out.println("numbers: " + java.util.Arrays.toString(numbers) +
                           ", scores: " + java.util.Arrays.toString(scores) +
                           ", marks: " + java.util.Arrays.toString(marks));

        // Print marks array elements using a loop
        System.out.println("mark array : ");
        for (int i = 0; i < marks.length; i++) { // Corrected 'lenght' to 'length'
            System.out.print(marks[i] + " ");
        }
        System.out.println(); // Print newline
    }
}