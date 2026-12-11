import java.util.*;

public class MaximumOccurringElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        Map<Integer, Integer> freq = new HashMap<>();
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            freq.put(arr[i], freq.getOrDefault(arr[i], 0) + 1);
        }
        int maxFreq = 0;
        int ans = Integer.MAX_VALUE;
        for (Map.Entry<Integer, Integer> entry : freq.entrySet()) {
            int val = entry.getKey();
            int count = entry.getValue();
            if (count > maxFreq || (count == maxFreq && val < ans)) {
                maxFreq = count;
                ans = val;
            }
        }
        System.out.println(ans);
    }
}
