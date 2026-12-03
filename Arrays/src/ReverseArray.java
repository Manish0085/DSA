import java.util.Scanner;

public class ReverseArray {


    public void reverse1(int[] arr, int n) {
        int[] duplicate = new int[n];
        int i = 0;
        for (int j = n-1; j >= 0; j--) {
            duplicate[i] = arr[j];
            i++;
        }

        for (int j = 0; j < n; j++) {
            arr[j] = duplicate[j];
        }
    }

    public void reverse2(int[] arr, int n) {
        int left = 0;
        int right = n-1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }

    }


    public void printArray(int[] arr, int n) {
        for (int num: arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        ReverseArray obj = new ReverseArray();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the array elements ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        obj.reverse2(arr, n);
        obj.printArray(arr, n);

    }


}
