import java.util.*;

public class DuplicateAndMissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        long actualSum = 0;
        long actualSqSum = 0;
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            actualSum += arr[i];
            actualSqSum += (long) arr[i] * arr[i];
        }
        long expectedSum = (long) n * (n + 1) / 2;
        long expectedSqSum = (long) n * (n + 1) * (2L * n + 1) / 6;
        long diff = actualSum - expectedSum;
        long sqDiff = actualSqSum - expectedSqSum;
        long sumPlus = sqDiff / diff;
        long duplicate = (diff + sumPlus) / 2;
        long missing = duplicate - diff;
        System.out.println("Duplicate: " + duplicate + ", Missing: " + missing);
    }
}
