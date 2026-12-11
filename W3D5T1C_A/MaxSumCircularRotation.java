import java.util.*;

public class MaxSumCircularRotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        int arraySum = 0;
        int currentVal = 0;
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            arraySum += arr[i];
            currentVal += i * arr[i];
        }
        int maxVal = currentVal;
        for (int j = 1; j < n; j++) {
            currentVal = currentVal + arraySum - n * arr[n - j];
            if (currentVal > maxVal) {
                maxVal = currentVal;
            }
        }
        System.out.println(maxVal);
    }
}
