class Solution {
    public int countDigits(int num) {
        ArrayList<Integer> digits = new ArrayList<>();

        int n = num;
        while(n>0){
            int rem = n%10;
            digits.add(rem);
            n/=10;
        }
        int count = 0 ;
        for(int d : digits){
            if(num%d==0){
                count++;
            }
        }

        return count;
        
    }
}