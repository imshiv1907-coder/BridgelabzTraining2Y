import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSumProblem {
    // Returns the two zero-based indices, or {-1, -1} if no pair exists.
    public static int[] twoSum(int[] arr, int target) {
        Map<Integer, Integer> indexMap = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            int needed = target - arr[i];

            if (indexMap.containsKey(needed)) {
                return new int[]{indexMap.get(needed), i};
            }
            indexMap.put(arr[i], i);
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;
        int[] answer = twoSum(arr, target);

        if (answer[0] == -1) {
            System.out.println("No two-sum solution found");
        } else {
            System.out.println("Indices: " + Arrays.toString(answer));
        }
    }
}
