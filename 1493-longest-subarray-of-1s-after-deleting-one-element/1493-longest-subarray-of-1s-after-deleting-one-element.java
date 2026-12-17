class Solution {
    public int longestSubarray(int[] nums) {
        int count=0;
        int ans=0;
        int i=0;
        int j=0;
        while(j<nums.length){
            if(nums[j]==0)count++;
            while(count>1){
                if(nums[i]==0)count--;
                i++;
            }
            if(count==1)ans=Math.max(ans,j-i);
            j++;
        }
        if(count==0)return nums.length-1;
        else return ans;
    }
}