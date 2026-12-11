import java.util.*;

public class MinimumDistanceBetweenElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int x = sc.nextInt();
        int y = sc.nextInt();
        int minDist = Integer.MAX_VALUE;
        int prev = -1;
        for (int i = 0; i < n; i++) {
            if (arr[i] == x || arr[i] == y) {
                if (prev != -1 && arr[i] != arr[prev]) {
                    minDist = Math.min(minDist, i - prev);
                }
                prev = i;
            }
        }
        System.out.println(minDist == Integer.MAX_VALUE ? -1 : minDist);
    }
}
