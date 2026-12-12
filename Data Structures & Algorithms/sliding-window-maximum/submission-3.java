class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {

        int j = k - 1;
        int i = 0;
        int maxele = Integer.MIN_VALUE;
        int l = 0;

        int[] res = new int[nums.length - k + 1];

        while (j < nums.length) {

            if (nums[i] > nums[j]) {
                maxele = Math.max(maxele, nums[i]);
            } else {
                maxele = Math.max(maxele, nums[j]);
            }

            i++;

            if (i > j) {
                res[l] = maxele;
                l++;

                j++;
                i = j - k + 1;
                maxele = Integer.MIN_VALUE;
            }
        }

        return res;
    }
}