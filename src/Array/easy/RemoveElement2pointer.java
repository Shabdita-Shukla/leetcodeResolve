package Array.easy;

import java.util.*;

public class RemoveElement2pointer {
    public static void main(String args[]) {
        int[] nums = {1,3,3,4};
        int val = 3;
        int k=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val)
                nums[k++]=nums[i];
        }
        System.out.println(k);
    }
}
