package array;

import java.util.Arrays;
import java.util.HashMap;

public class two_sum_hashtable {

    public static int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (map.containsKey(complement)) { // true
                return new int[] { map.get(complement), i };
            }

            map.put(nums[i], i); // 3,0
        }

        return new int[] {};
    }


    public static void main(String[] args) {
        int[] nums = {3,3};
        int target = 6;
        System.out.println(Arrays.toString(twoSum(nums, target)));

    }
}
