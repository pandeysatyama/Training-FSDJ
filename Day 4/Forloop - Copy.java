package Day_4; // Package names cannot have spaces

public class Forloop {
    public static void main(String[] args) {
        // Print numbers from 0 to 9 using a for loop
        for (int i = 0; i < 10; i++) {
            System.out.println(i); // Print current value of i
            if (i == 5) { // Use '==' for comparison
                continue; // Skips to next iteration (no effect here)
            }
        }
    }
}