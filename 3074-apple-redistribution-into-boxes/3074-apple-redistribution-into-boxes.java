class Solution {
    public int minimumBoxes(int[] apple, int[] capacity) {
        int n = apple.length;
        int m = capacity.length;

        int total = 0 ;
        for(int a : apple){
            total += a;
        }
        Arrays.sort(capacity);
        int box = 0;
        for(int i= m-1; i>=0 ;i--){
            if(total<=0){
                return box;
            }
            else{
                total-=capacity[i];
                box++;
            }
        }
        return box;
    }
}