import java.util.*;
public class RankTransform {

    public static int[] RankTransform(int[]arr){
        int[] sortedArr=arr.clone();
        Arrays.sort(sortedArr);

        Map<Integer, Integer>rankMap =new HashMap<>();
        int rank =1;
        for(int num : sortedArr){
            if(!rankMap.containsKey(num)){
                rankMap.put(num, rank);
                rank++;
            }
        }
        int[] result = new int[arr.length];
        for(int i = 0;i< arr.length;i++){
            result[i] = rankMap.get(arr[i]);

        }
        return result;

    }
public static void main(String[] args) {
        int[] arr = {40, 10, 20, 30};
        int[] result = RankTransform(arr);
        System.out.println(Arrays.toString(result));
    }
}