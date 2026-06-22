import java.util.Arrays;
import java.util.Scanner;

/**
 * Topics covered: Methods, Pass-by-Value, Variable Arguments (Varargs),
 * Method Overloading, Shadowing, and Basic Algorithmic Problem Solving.
 */
class CoreJavaConcepts {

    // 1. Shadowing Example Variable
    // Class-level variable (static context)
    static int x = 90; 

    public static void main(String[] args) {
        
        // --- 2. Basic Methods ---
        greeting();
        
        int res = sum(10, 20);
        System.out.println("Sum Result: " + res);
        
        // --- 3. Pass-by-Value Concept ---
        // Note: Primitive data types only have pass-by-value.
        // There is NO true pass-by-reference in Java.
        int a = 1, b = 2;
        System.out.println("Swapped Array: " + Arrays.toString(swap(a, b))); 
        
        // --- 4. Shadowing Demonstration ---
        System.out.println("Global x before shadowing: " + x); // Prints 90
        int x = 40; // This local variable hides/shadows the class variable 'x'
        System.out.println("Local x (Shadowed): " + x); // Prints 40
        System.out.println("Global x accessible via class name: " + CoreJavaConcepts.x); // Prints 90

        // --- 5. Variable Arguments (Varargs) ---
        varArgs(10, 20, 30, 40, 50);

        // --- 6. Method Overloading ---
        // Java decides at compile time which method to run based on the arguments provided.
        System.out.println("Overloaded Sum (2 ints): " + sum(5, 10));
        System.out.println("Overloaded Sum (3 ints): " + sum(5, 10, 15));
        System.out.println("Overloaded Sum (doubles): " + sum(5.5, 4.5));

        // --- 7. Algorithmic Functions ---
        int checkNum = 17;
        System.out.println("Is " + checkNum + " Prime? " + isPrime(checkNum));

        int armstrongNum = 153;
        System.out.println("Is " + armstrongNum + " an Armstrong Number? " + isArmstrong(armstrongNum));

        // --- 8. User Input Example (Uncomment to use) ---
        /*
        Scanner in = new Scanner(System.in);
        System.out.print("Enter your name: ");
        String num = in.nextLine();
        System.out.println("Hello, " + num);
        in.close(); // Remember to always close your scanners!
        */
    }

    /**
     * Prints a standard greeting message.
     */
    static void greeting() {
        System.out.println("Good morning!");
    }

    /**
     * Standard addition method.
     */
    static int sum(int a, int b) {
        return a + b;
    }

    /**
     * Method Overloading Example 1: Takes three integers.
     */
    static int sum(int a, int b, int c) {
        return a + b + c;
    }

    /**
     * Method Overloading Example 2: Takes two doubles.
     */
    static double sum(double a, double b) {
        return a + b;
    }

    /**
     * Simulates a swap by pack-returning elements into an array.
     */
    static int[] swap(int a, int b) { 
        int temp = a;
        a = b;
        b = temp;
        return new int[]{a, b};
    }

    /**
     * Variable Arguments (Varargs) demonstration.
     * Note: Varargs parameter must always be the last parameter in the list.
     */
    static void varArgs(int... v) { 
        System.out.println("Varargs Array Output: " + Arrays.toString(v));
    }

    /**
     * Checks if a number is Prime.
     * Optimized up to the square root of the number.
     */
    static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false; // Found a factor, not prime
            }
        }
        return true;
    }

    /**
     * Checks if a number is an Armstrong Number.
     * An Armstrong number is equal to the sum of its digits raised to the power of the total number of digits.
     * Example: 153 = 1³ + 5³ + 3³ = 1 + 125 + 27 = 153
     */
    static boolean isArmstrong(int n) {
        int original = n;
        int sum = 0;
        int digits = String.valueOf(n).length(); // Easily count digits

        while (n > 0) {
            int rem = n % 10;
            sum += Math.pow(rem, digits);
            n = n / 10;
        }
        return original == sum;
    }
}
