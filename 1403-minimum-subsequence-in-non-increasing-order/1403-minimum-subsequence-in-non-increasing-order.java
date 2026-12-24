class Solution {
    public List<Integer> minSubsequence(int[] nums) {
        int n = nums.length;
        List<Integer>res = new ArrayList<>();
        int total = 0 ;

        for(int num : nums){
            total+=num;
        }
        Arrays.sort(nums);
        int csum = 0;

        for(int i=n-1; i>=0 ;i--){
            if(csum> total-csum){
                return res;
            }
            else{
                csum+=nums[i];
                res.add(nums[i]);
            }
        }
       return res;
    }
}