import java.util.*;
public class SmallestMissingPositive {
    public static int smallestMissingPositive(int[] arr) {
        Set<Integer> set = new HashSet<>();
        for (int num : arr) {
            if (num > 0) {
                set.add(num);
            }
        }
        int missing = 1;
        while (set.contains(missing)) {
            missing++;
        }
        return missing;
    }

    public static void main(String[] args) {
        int[] arr = {3, 4, -1, 1};
        int result = smallestMissingPositive(arr);
        System.out.println(result); // Output: 2
    }
}