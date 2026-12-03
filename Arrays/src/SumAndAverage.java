import java.util.Scanner;

public class SumAndAverage {

    public int sum(int[] arr, int n) {
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        return sum;
    }

    public double avg(int[] arr, int n) {
        double sum = sum(arr, n);
        double avg = sum / n;
        return avg;
    }
    public static void main(String[] args) {
        SumAndAverage obj = new SumAndAverage();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the array elements");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Sum of array elements: " + obj.sum(arr, n));
        System.out.println("Average of array elements: " + obj.avg(arr, n));
    }


}
