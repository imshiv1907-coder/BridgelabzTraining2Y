import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {
    public static int longestConsecutive(int[] arr) {
        Set<Integer> set = new HashSet<>();

        for (int value : arr) {
            set.add(value);
        }

        int longest = 0;
        for (int value : set) {
            // A sequence starts when the previous number is absent.
            if (!set.contains(value - 1)) {
                int current = value;
                int length = 1;

                while (set.contains(current + 1)) {
                    current++;
                    length++;
                }
                longest = Math.max(longest, length);
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2};
        System.out.println("Longest consecutive sequence length: " +
                longestConsecutive(arr));
    }
}
