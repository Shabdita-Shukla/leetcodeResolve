package Array.easy;

import java.util.*;
//Example 1:
//
//Input: nums = [3,2,3]
//Output: 3
//Example 2:
//
//Input: nums = [2,2,1,1,1,2,2]
//Output: 2
public class MajorityElement {
    public static void main(String args[]) {
        int[] nums = {1, 1, 1, 2, 2, 2, 2, 5};
        int count = (int) Math.ceil(nums.length / 2.0);
        HashMap<Integer, Integer> hm = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            hm.put(nums[i], hm.getOrDefault(nums[i], 0) + 1);
        }
        System.out.println("count "+count);

        for (Map.Entry<Integer, Integer> entry : hm.entrySet()) {
            if (entry.getValue() >= count)
                System.out.println("key "+entry.getKey());
        }
        System.out.println("No majority");
    }
}
