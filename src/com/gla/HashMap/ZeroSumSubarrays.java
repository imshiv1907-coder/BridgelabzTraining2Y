import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ZeroSumSubarrays {
    // Each returned pair contains [starting index, ending index].
    public static List<int[]> findAllSubarrays(int[] arr) {
        List<int[]> result = new ArrayList<>();
        Map<Integer, List<Integer>> prefixMap = new HashMap<>();

        prefixMap.computeIfAbsent(0, key -> new ArrayList<>()).add(-1);
        int sum = 0;

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];

            if (prefixMap.containsKey(sum)) {
                for (int previousIndex : prefixMap.get(sum)) {
                    result.add(new int[]{previousIndex + 1, i});
                }
            }

            prefixMap.computeIfAbsent(sum, key -> new ArrayList<>()).add(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, -3, 3, -1, -2};
        List<int[]> answer = findAllSubarrays(arr);

        if (answer.isEmpty()) {
            System.out.println("No zero-sum subarray found");
        } else {
            System.out.println("Zero-sum subarray index ranges:");
            for (int[] range : answer) {
                System.out.println("Start: " + range[0] + ", End: " + range[1]);
            }
        }
    }
}
