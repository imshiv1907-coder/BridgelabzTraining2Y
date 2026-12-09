import java.util.HashMap;
import java.util.Map;

public class PairWithGivenSum {
    public static boolean hasPair(int[] arr, int target) {
        Map<Integer, Integer> seen = new HashMap<>();

        for (int value : arr) {
            int needed = target - value;

            if (seen.containsKey(needed)) {
                System.out.println("Pair found: " + needed + " and " + value);
                return true;
            }
            seen.put(value, 1);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        int target = 9;

        if (!hasPair(arr, target)) {
            System.out.println("Pair not found");
        }
    }
}
