import java.util.Scanner;

public class SortedArray {


    public boolean isSorted(int[] arr, int n) {
        for (int i = 1; i < n; i++) {
            if (arr[i-1] > arr[i])
                return false;
        }
        return true;
    }
    public static void main(String[] args) {
        SortedArray obj = new SortedArray();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the array elements");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Is array Sorted: " + obj.isSorted(arr, n));
    }
}
