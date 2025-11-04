public class DivideConquer {

    public static void printArr(String str[]) {
        for(int i = 0; i < str.length; i++) {
            System.out.print(str[i] + " ");
        }
    }

    // 1. Merge Sort
    public static void mergeSort(int arr[], int si, int ei) {
        if(si >= ei) {
            return;
        }

        int mid = si + (ei - si) / 2;
        mergeSort(arr, si, mid);
        mergeSort(arr, mid+1, ei);

        merge(arr, si, mid, ei);
    }

    // merge method to merge the sorted part
    public static void merge(int arr[], int si, int mid, int ei) {
        int temp[] = new int[ei-si+1];
        int i = si; // idx for 1st sorted part
        int j = mid + 1; // idx for 2nd sorted part
        int k = 0; // idx for temp

        while(i <= mid && j <= ei) {
            if(arr[i] < arr[j]) {
                temp[k] = arr[i];
                i++;
            } else {
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        // for leftover elements of 1st sorted part
        while(i <= mid) {
            temp[k++] = arr[i++];
        }

        // for leftover elements of 2nd sorted part
        while(j <= ei) {
            temp[k++] = arr[j++];
        }

        // copy temp to original array
        for(k = 0, i = si; k < temp.length; k++, i++) {
            arr[i] = temp[k];
        }
    }


    // 2. Quick Sort
    public static void quickSort(int arr[], int si, int ei) {
        if(si >= ei) {
            return;
        }
        // last element
        int pidx = partition(arr, si, ei);
        quickSort(arr, si, pidx-1); // left
        quickSort(arr, pidx+1, ei); // right
    }

    public static int partition(int arr[], int si, int ei) {
        int pivot = arr[ei];
        int i = si-1; // to make place for elements smaller than pivot

        for(int j = si; j < ei; j++) {
            if(arr[j] <= pivot) {
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        i++;
        int temp = pivot;
        arr[ei] = arr[i];
        arr[i] = temp;

        return i;
    }


    // 3. Search in sorted rotated array
    public static int search(int arr[], int target, int si, int ei) {
        if(si > ei) {
            return -1;
        }

        int mid = si + (ei - si) / 2;

        // FOUND CASE
        if(arr[mid] == target) {
            return mid;
        }

        // mid lies on L1
        if(arr[si] <= arr[mid]) {
            // case a : left part
            if(arr[si] <= target && target <= arr[mid]) {
                return search(arr, target, si, mid-1);
            } else {
                // case b : right part
                return search(arr, target, mid+1, ei);
            }
        } 

        // mid lies on L2
        else {
            // case c : right part
            if(arr[mid] <= target && target <= arr[ei]) {
                return search(arr, target, mid+1, ei);
            } else {
                // case d : left part
                return search(arr, target, si, mid-1);
            }
        }
    }

    // 4. Merge Sort for strings 
    public static void mergeSortString(String str[] , int si, int ei) {
        if(si >= ei) {
            return;
        }

        int mid = si + (ei - si) / 2;
        mergeSortString(str, si, mid);
        mergeSortString(str, mid+1, ei);

        mergeStr(str, si, mid, ei);
    }

    public static void mergeStr(String str[], int si, int mid, int ei) {
        String temp[] = new String[ei-si+1];
        int i = si;
        int j = mid+1;
        int k = 0;

        while(i <= mid && j <= ei) {
            if(str[i].compareTo(str[j]) < 0) {
                temp[k] = str[i];
                i++;
            } else {
                temp[k] = str[j];
                j++;
            }
            k++;
        }

        while(i <= mid) {
            temp[k++] = str[i++];
        }

        while(j <= ei) {
            temp[k++] = str[j++];
        }

        for(k = 0, i = si; k < temp.length; i++, k++) {
            str[i] = temp[k];
        }
    }


    // 5. Calculate x^n
    public static int power(int x, int n) {
        if(n == 0) {
            return 1;
        }

        int halfPower = power(x, n/2);
        int halfPowerSquare = halfPower * halfPower;

        if(n % 2 != 0) {
            return x * halfPowerSquare;
        }

        return halfPowerSquare;
    }

    // 6. Factorial
    public static int fact(int n) {
        if(n == 0 || n == 1) {
            return 1;
        }

        return n * fact(n-1);
    } 

    // 7. Fibonacci
    public static int fib(int n) {
        if(n == 0 || n == 1) {
            return n;
        }

        return fib(n-1) + fib(n-2);
    }

    // 8. Sum of Digits
    public static int sumOfDig(int n) {
        if(n == 0) {
            return 0;
        }

        return (n % 10) + sumOfDig(n/10);
    }

    // 9. Reverse a string 
    public static String reverse(String str) {
        if(str.length() <= 1) {
            return str;
        }

        return reverse(str.substring(1)) + str.charAt(0);
    }

    // 10. Check if string is palindrome or not
    public static boolean isPalindrome(String str) {
        if(str.length() <= 1) {
            return true;
        }

        if(str.charAt(0) != str.charAt(str.length()-1)) {
            return false;
        }

        return isPalindrome(str.substring(1, str.length()-1));
    }

    // 11. Minimum in array
    public static int findMin(int arr[], int idx) {
        if(idx == arr.length-1) {
            return arr[idx];
        }

        int minInRestArr = findMin(arr, idx+1);
        return Math.min(arr[idx], minInRestArr);
    }

    public static void main(String args[]) {
        int arr[] = {1, 5, 4, 7, 12};
        System.out.println(findMin(arr, 0));
    }
}