package LanQiaoCup;

public class minSubArrayLen {
    public int minSubArrayLen(int target, int[] nums) {
        int total=0;
        int left=0;
        int result=Integer.MAX_VALUE;
        for (int i=0;i<nums.length;i++){
            total+=nums[i];
            while (total>=target){
                total-=nums[left];
                result=Math.min(result,i-left+1);
                left++;
            }
        }
        if (result==Integer.MAX_VALUE) return 0;
        else return result;
    }
}
