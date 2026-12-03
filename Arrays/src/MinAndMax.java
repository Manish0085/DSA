import java.util.Scanner;

public class MinAndMax {

    public int min(int[] arr, int n) {
        int min = arr[0];
        for (int num : arr) {
            if (min > num)
                min = num;
        }
        return min;
    }

    public int max(int[] arr, int n) {
        int max = arr[0];
        for (int num : arr) {
            if (max < num)
                max = num;
        }
        return max;
    }
    public static void main(String[] args) {
        MinAndMax obj = new MinAndMax();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the array elements");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("min of array elements: " + obj.min(arr, n));
        System.out.println("max of array elements: " + obj.max(arr, n));
    }


}
