import java.util.HashMap;

public class TargetSumPairFinder {

    public static int[] findTargetSumPair(int[] nums, int target) {
        HashMap<Integer, Boolean> map = new HashMap<>();

        for (int num : nums) {
            int complement = target - num;

            if (map.containsKey(complement)) {
                return new int[]{complement, num}; // return the actual pair
            }

            map.put(num, true); // store the number we've seen
        }

        return new int[]{}; // return empty if no pair found
    }

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] pair = findTargetSumPair(nums, target);

        if (pair.length == 2) {
            System.out.println("Pair found: " + pair[0] + " + " + pair[1] + " = " + target);
        } else {
            System.out.println("No pair found.");
        }
    }
}
