import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] arr = {3, 4, 0, 6, 7, 8, 9, 5};
        int k = sc.nextInt();

        int sum = 0;

        // First window sum
        for (int i = 0; i < k; i++) {
            sum += arr[i];
        }

        int max_sum = sum;

        // Sliding window
        for (int j = k; j < arr.length; j++) {
            sum = sum - arr[j - k] + arr[j];
            max_sum = Math.max(max_sum, sum);
        }

        System.out.println(max_sum);
    }
}