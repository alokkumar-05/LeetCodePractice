class Solution {
    public int largestAltitude(int[] gain) {
        int n  = gain.length;
        int base = 0 ;
        int alt = 0 ;
        for(int i= 0 ; i<n ; i++){
            base = base+gain[i];
            alt = Math.max(alt,base);
        }
        return alt ;
    }
}