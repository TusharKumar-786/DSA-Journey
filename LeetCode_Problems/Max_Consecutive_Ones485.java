package Kunal_Youtube.LeetCode_Problems;

public class Max_Consecutive_Ones485 {
    static int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int maxCount = 0;
        for(int i=0; i<nums.length; i++){
            
            if(nums[i] ==1){
                count++;
            }
            else{
                count=0;
            }
            maxCount = Math.max(count, maxCount);
        }
        return maxCount;
    }
    public static void main(String[] args) {
        int[] nums = {1,1,0,1,1,1};
        System.out.println(findMaxConsecutiveOnes(nums));
    }
}
