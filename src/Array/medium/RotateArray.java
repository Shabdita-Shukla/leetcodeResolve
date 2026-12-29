package Array.medium;
//Input: nums = [1,2,3,4,5,6,7], k = 3
//Output: [5,6,7,1,2,3,4]
public class RotateArray {
    public static void main(String args[]) {
        int[] nums = {1,2,3,4,5,6,7,8};
        int n=nums.length;
        int k=3;
        k=k%n;
        reverseArr(nums,0,n-1);
        reverseArr(nums,0,k-1);
        reverseArr(nums,k,n-1);
        for(int i:nums){
            System.out.println(i);
        }
    }

    static void reverseArr(int[] nums, int s,int e){
        while(s<e){
            int temp=nums[s];
            nums[s]=nums[e];
            nums[e]=temp;
            s++;
            e--;
        }
    }
}
