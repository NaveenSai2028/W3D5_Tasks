import java.util.*;

public class ClosestPairToTarget {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        Arrays.sort(arr);
        int left = 0;
        int right = n - 1;
        int minDiff = Integer.MAX_VALUE;
        int first = 0;
        int second = 0;
        while (left < right) {
            int sum = arr[left] + arr[right];
            int diff = Math.abs(sum - k);
            if (diff < minDiff) {
                minDiff = diff;
                first = arr[left];
                second = arr[right];
            }
            if (sum < k) {
                left++;
            } else {
                right--;
            }
        }
        System.out.println(first + " + " + second + " = " + (first + second));
    }
}
