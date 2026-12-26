class Solution {
    public int minPairSum(int[] nums) {
        int n = nums.length;
        int msum = 0;
        Arrays.sort(nums);

        int left = 0 ;
        int right =n-1;

        while(left<right){
            int sum = nums[left]+nums[right];
            msum = Math.max(msum,sum);
            left++;
            right--;
        }
        return msum;
    }
}