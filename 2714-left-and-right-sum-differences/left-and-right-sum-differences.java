class Solution {
    public int[] leftRightDifference(int[] nums) {
        int n=nums.length;
        int leftsum[]=new int [n];
        leftsum[0]=0;
        int rightsum[]=new int [n];
         rightsum[n-1]=0;
        int ans[]=new int [n];
        for(int i=0;i<n-1;i++){
            leftsum[i+1]=leftsum[i]+nums[i];
            rightsum[n-i-2]=rightsum[n-i-1]+nums[n-i-1];
        }
        for(int i=0;i<n;i++){
            ans[i]=Math.abs(leftsum[i]-rightsum[i]);
        }
        
        return ans;
        
    }
}