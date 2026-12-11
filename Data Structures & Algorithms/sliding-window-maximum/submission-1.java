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
                i++;
            }         
            else{
                i++;
                maxele=Math.max(nums[j],maxele);         
            }

            if(j==i){
            res[l]=maxele;
            l++;
                j++;
                i--;
                maxele = Integer.MIN_VALUE;
            }
        }
        return res;

    }
}
