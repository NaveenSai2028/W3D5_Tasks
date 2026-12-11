import java.util.*;

public class SubarraysProductLessThanK {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int k = sc.nextInt();
        if (k <= 1) {
            System.out.println(0);
            return;
        }
        long prod = 1;
        int left = 0;
        int count = 0;
        for (int right = 0; right < n; right++) {
            prod *= arr[right];
            while (prod >= k && left <= right) {
                prod /= arr[left++];
            }
            count += right - left + 1;
        }
        System.out.println(count);
    }
}
