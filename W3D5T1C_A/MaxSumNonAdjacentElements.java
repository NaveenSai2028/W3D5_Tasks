import java.util.*;

public class MaxSumNonAdjacentElements {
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
        int include = arr[0];
        int exclude = 0;
        for (int i = 1; i < n; i++) {
            int newInclude = exclude + arr[i];
            int newExclude = Math.max(include, exclude);
            include = newInclude;
            exclude = newExclude;
        }
        System.out.println(Math.max(include, exclude));
    }
}
