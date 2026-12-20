class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;

        HashSet<Integer> st = new HashSet<>();
        int highest = Integer.MIN_VALUE;

        for(int num:nums){
            st.add(num);
            highest = Math.max(highest,num);
        }

        for(int i = 1 ; i<=highest; i++){
            if(!st.contains(i)){
                return i;
            }
        }

        return Math.max(1, Math.min(highest + 1, n + 1));
    }

}