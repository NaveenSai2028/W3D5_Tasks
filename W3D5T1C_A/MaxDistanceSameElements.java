import java.util.*;

public class MaxDistanceSameElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Map<Integer, Integer> firstIndex = new HashMap<>();
        int maxDist = 0;
        for (int i = 0; i < n; i++) {
            if (!firstIndex.containsKey(arr[i])) {
                firstIndex.put(arr[i], i);
            } else {
                maxDist = Math.max(maxDist, i - firstIndex.get(arr[i]));
            }
        }
        System.out.println(maxDist);
    }
}
