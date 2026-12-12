class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
    

        int j=k-1;
        int i=0;
        int maxele=Integer.MIN_VALUE;
        int l=0;

        if(j==i)
            return new int [] {nums[i]};
        int res[] = new int[nums.length - k + 1];

        while(j<nums.length){
            if(nums[i]>nums[j]){
                maxele=Math.max(nums[i],maxele);
            }         
            else{
                maxele=Math.max(nums[j],maxele);         
            }
                i++;

            if(i>j){
            res[l]=maxele;
            l++;
                j++;
                i=j-k+1;
                maxele = Integer.MIN_VALUE;
            }
        }
        return res;

    }
}