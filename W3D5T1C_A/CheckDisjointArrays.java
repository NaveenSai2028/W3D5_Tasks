import java.util.*;

public class CheckDisjointArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < n1; i++) {
            set.add(sc.nextInt());
        }
        int n2 = sc.nextInt();
        boolean disjoint = true;
        for (int i = 0; i < n2; i++) {
            if (set.contains(sc.nextInt())) {
                disjoint = false;
            }
        }
        System.out.println(disjoint);
    }
}
