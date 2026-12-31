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

    public static void countdown(int n) {
        System.out.println("Before: " + n);
        if (n <= 1) {
            return;
        }
        countdown(n - 1);
        System.out.println("After: " + n);
    }

    public static int sumArray(int [] nums) {
        return sumArray(nums, 0);
    }

    public static int sumArray(int [] nums, int index) {
        if (nums.length == 0) {
            return 0;
        }

        if (index == nums.length - 1) {
            return nums[index];
        }

        return nums[index] + sumArray(nums, index + 1);
    }

    public static boolean isPalindrome(String str) {
        int start = 0;
        int end = str.length() - 1;
        return isPalindrome(start, end, str);
    }

    public static boolean isPalindrome(int start, int end, String str) {
        if (start < end) {
            if (str.charAt(start) != str.charAt(end)) {
                return false;
            }
            return isPalindrome(start + 1, end - 1, str);
        }
        return true;
    }

    public static int fibonacci(int n) {
        if (n == 0) {
            return 0;
        }
        if (n == 1) {
            return 1;
        }
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        //int n = 0;
        //System.out.printf("Factorial: %s: %s%n", n, factorial(n));
        //countdown(3);

        //int [] nums = {-3, 5, -2};
        //System.out.println("Total sum: " + sumArray(nums));

        //String str = "radar";
        //System.out.println(isPalindrome(str));

        int n = 7;
        System.out.println(fibonacci(n));
    }
}
