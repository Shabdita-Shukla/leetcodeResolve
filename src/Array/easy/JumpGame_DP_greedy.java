package Array.easy;
//Example 1:
//
//Input: nums = [2,3,1,1,4]
//Output: true
//Explanation: Jump 1 step from index 0 to 1, then 3 steps to the last index.
//        Example 2:
//
//Input: nums = [3,2,1,0,4]
//Output: false
//Explanation: You will always arrive at index 3 no matter what. Its maximum jump length is 0, which makes it impossible to reach the last index.
//When a problem asks whether you can reach the end of an array using jumps, first think about maintaining the maximum reachable index.
public class JumpGame_DP_greedy {
    public static void main(String args[]) {
        int[] nums = {2, 3, 1, 1, 4};
        int maxReach = 0;
        for (int i = 0; i < nums.length; i++) {
            if (i > maxReach)
                System.out.println(false);
            maxReach = Math.max(maxReach, nums[i] + i);
            if (maxReach >= nums.length - 1)
                System.out.println(true);
        }
    }
}
