class Solution {
    public int thirdMax(int[] nums) {
         Arrays.sort(nums);
         int count=1;
         int ans = nums[nums.length - 1];
         for(int i=nums.length-1;i>0;i--){
            if(nums[i]!=nums[i-1]){
                count++;
            }
            if(count==3){
                ans=nums[i-1];
                break;
            }

    }
    return ans;
    }
}