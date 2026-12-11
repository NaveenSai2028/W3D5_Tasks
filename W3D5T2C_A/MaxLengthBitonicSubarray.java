import java.util.*;

public class MaxLengthBitonicSubarray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        if (n == 0) {
            System.out.println(0);
            return;
        }
        int[] inc = new int[n];
        int[] dec = new int[n];
        inc[0] = 1;
        dec[n - 1] = 1;
        for (int i = 1; i < n; i++) {
            inc[i] = (arr[i] >= arr[i - 1]) ? inc[i - 1] + 1 : 1;
        }
        for (int i = n - 2; i >= 0; i--) {
            dec[i] = (arr[i] >= arr[i + 1]) ? dec[i + 1] + 1 : 1;
        }
        int maxLen = inc[0] + dec[0] - 1;
        for (int i = 1; i < n; i++) {
            maxLen = Math.max(maxLen, inc[i] + dec[i] - 1);
        }
        System.out.println(maxLen);
    }
}
