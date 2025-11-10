public class Recursion {

    // 1.Sum of n natural numbers
    public static int sumOfN(int n) {
        if (n == 1) {
            return 1;
        }
        return n + sumOfN(n - 1);
    }

    // 2.Factorial of n
    public static int fact(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * fact(n - 1);
    }

    // 3. Fibonacci
    public static int fib(int n) {
        if (n == 0 || n == 1) {
            return n;
        }

        return fib(n - 1) + fib(n - 2);
    }

    // 4. Power of 2
    public static boolean isPowerOfTwo(int n) {
        if (n == 1) {
            return true;
        }
        if (n <= 0) {
            return false;
        }

        if (n % 2 != 0) {
            return false;
        }

        return isPowerOfTwo(n / 2);
    }

    // 5.Power of 3
    public static boolean isPowerOfThree(int n) {
        if(n == 1) {
            return true;
        }
        if(n <= 0) {
            return false;
        }

        if(n % 3 != 0) {
            return false;
        }

        return isPowerOfThree(n / 3);
    }


    // Backtracking 
    // 1. Backtracking on arrays
    public static void changeArr(int arr[], int i, int val) {
        // base case
        if(i == arr.length) {
            printArr(arr);
            return;
        }

        // recursion
        arr[i] = val;
        changeArr(arr, i+1, val+1);
        arr[i] = val-2;
    }

    public static void printArr(int arr[]) {
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }


    // 2. Find Subsets
    public static void findSubsets(String str, String ans, int i) {
        // base case
        if(i == str.length()) {
            if(ans.length() == 0) {
                System.out.println("null");
            } else {
                System.out.println(ans);
            }
            return;
        }

        // Yes choice
        findSubsets(str, ans+str.charAt(i), i+1);

        // No choice
        findSubsets(str, ans, i+1);
    }


    // 3. Find Permutation 
    public static void findPermutation(String str, String ans) {
        // base case
        if(str.length() == 0) {
            System.out.println(ans);
            return;
        }

        //recursion
        for(int i = 0; i < str.length(); i++) {
            char curr = str.charAt(i);
            String newStr = str.substring(0, i) + str.substring(i+1);
            findPermutation(newStr, ans + curr);
        }
    }

    public static void main(String args[]) {
        String str = "abc";
        findPermutation(str, "");
    }
}