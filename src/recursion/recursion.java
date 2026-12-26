package recursion;

public class recursion {
    public static int factorial(int n) {
        // Base case
        if (n <= 1) {
            return 1;
        }
        // Recursive call to calculate factorial
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.printf("Factorial: %s: %s%n", n, factorial(n));
    }
}
