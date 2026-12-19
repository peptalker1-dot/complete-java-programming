//Even experienced Java developers make mistakes. The key is learning how to spot and fix them
//Compile-Time Error	Detected by the compiler. Prevents code from running.
//Runtime Error	Occurs while the program is running. Often causes crashes.
//Logical Error	Code runs but gives incorrect results. Hardest to find.
public class Main {
    public static void main(String[] args) {
        // Compile-Time Error Example
        // int number = "Hello"; // This will cause a compile-time error because of type mismatch

        // Runtime Error Example
        // int[] numbers = {1, 2, 3};
        // System.out.println(numbers[5]); // This will cause a runtime error (ArrayIndexOutOfBoundsException)

        // Logical Error Example
        int a = 5;
        int b = 10;
        int sum = a - b; // This is a logical error; it should be a + b
        System.out.println("The sum is: " + sum); // This will print an incorrect result
    }
}