class Solution {
    public int[] twoSum(int[] nums, int target) {
        // int result[]= new int[2];
        int j=nums.length-1;
        for(int i=0; i<nums.length;){
           
            if(nums[i]+nums[j]==target)
                return new int[] {i,j};
            else if(nums[i]+nums[j]>target)
                    j--;
            else
                i++;
        }
                return new  int[] {0,0};
    }
}
