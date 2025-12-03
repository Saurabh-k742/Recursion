public class Basics {

    // 1. Print 1 to N 
    public static void printNum(int n) {
        if(n == 1) {
            System.out.print(1 + " ");
            return;
        }

        printNum(n-1);
        System.out.print(n + " ");
    }

    // 2. Print N to 1
    public static void printNToOne(int n) {
        if(n == 1) {
            System.out.print(1 + " ");
            return;
        }

        System.out.print(n + " ");
        printNToOne(n-1);
    }

    // 3. Print sum of N
    public static int sum(int n) {
        if(n == 1) {
            return 1;
        }

        return n + sum(n-1);
    }

    // 4. Print each character of a string 
    public static void printChars(String str) {
        if(str.length() == 0) {
            return;
        }

        System.out.print(str.charAt(0) + " ");

        printChars(str.substring(1));
    }

    // 5. Reverse a string
    public static String reverseString(String str) {
        if(str.length() == 0) {
            return "";
        }

        return str.charAt(str.length()-1) + reverseString(str.substring(0, str.length()-1));
    }

    

    // N-Queens
    public static void nQueens(char board[][], int row) {
        if(row == board.length) {
            printBoard(board);
            return;
        }

        for(int j = 0; j < board.length; j++) {
            board[row][j] = 'Q';
            nQueens(board, row+1);
            board[row][j] = 'X';
        }
    }

    public static void printBoard(char board[][]) {
        System.out.println("--------Chess Board----------");
        for(int i = 0; i < board.length; i++) {
            for(int j = 0; j < board.length; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    // 6. Sum of digit 
    public static int sumOfDig(int n) {
        if(n == 0) {
            return 0;
        }

        int ld = n % 10;
        return ld + sumOfDig(n/10);
    }

    // 7. Product of digits
    public static int prodOfDig(int n) {
        if(n == 0) {
            return 0;
        }
        if(n < 10) {
            return n;
        }

        int ld = n % 10;
        return ld * prodOfDig(n/10);
    }

    // 8. Count the number of digits
    public static int countDig(int n) {
        if(n < 0) {
            n = -n;
        }

        if(n == 0) {
            return 1;
        }

        if(n < 10) {
            return 1;
        }

        return 1 + countDig(n/10);
    }

    // 9. Reverse a digit 
    public static void reverse(int n) {
        if(n == 0) {
            return;
        }

        int ld = n % 10;
        System.out.print(ld + " ");
        reverse(n/10);
    }

    // 10. Print each element of array
    public static void printArr(int num[], int idx) {
        if(idx == num.length) {
            return;
        }

        System.out.print(num[idx] + " ");

        printArr(num, idx+1);
    }

    // 11. Find maximum in array
    public static int findMax(int arr[], int idx) {
        if(idx == arr.length-1) {
            return arr[idx];
        }

        int maxInRest = findMax(arr, idx+1);
        return Math.max(arr[idx], maxInRest);
    }

    // 12. Find sum of array elements
    public static int calSum(int arr[], int idx) {
        if(idx == arr.length-1) {
            return arr[idx];
        }

        return arr[idx] + calSum(arr, idx+1);
    }

    // 13. Check if array is sorted in increasing order
    public static boolean isSorted(int arr[], int idx) {
        if(idx == arr.length-1) {
            return true;
        }

        if(arr[idx] < arr[idx+1]) {
            return isSorted(arr, idx+1);
        } else {
            return false;
        }
    }

    // 14. Search for an element using linear search
    public static int searchKey(int arr[], int idx, int key) {
        if(idx == arr.length) {
            return -1;
        }

        if(arr[idx] == key) {
            return idx;
        }
        return searchKey(arr, idx+1, key);
    }

    // 15. Count the number of occurences
    public static int countOccurences(int arr[], int idx, int val, int count) {
        if(idx == arr.length) {
            return count;
        }
        if(arr[idx] == val) {
            count++;
        }
        return countOccurences(arr, idx+1, val, count);
    }

    // 16. Reverse the array
    public static void reverseArr(int arr[], int idx) {
        if(idx == arr.length) {
            return;
        }

        reverseArr(arr, idx+1);

        System.out.print(arr[idx] + " ");
    }

    // 17. Elimination Game
    public static int lastRemaining(int n) {
        return helper(n);
    }

    private static int helper(int n) {
        if(n == 1) {
            return 1;
        }

        return 2 * (1 + (n/2 - helper(n/2)));
    }
 
    public static void main(String args[]) {
        // int n = 2;
        // char board[][] = new char[n][n];

        // for(int i = 0; i < board.length; i++) {
        //     for(int j = 0; j < board.length; j++) {
        //         board[i][j] = 'X';
        //     }
        // }
        // nQueens(board, 0);

        System.out.println(lastRemaining(5));
    }
}
