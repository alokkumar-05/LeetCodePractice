class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int n  = nums.length;
        int right =  0 ; 
        int mlen = 0;

        for(int left = 0 ;left<n ;left++){
            if(nums[left]==0){
                continue;
            }
            right = left;

            while(right<n && nums[right]==1 ){
                right++;
            }
            int len = right-left;
            mlen =Math.max(mlen ,len);
            left = right;
        }


        return mlen;

    }
}