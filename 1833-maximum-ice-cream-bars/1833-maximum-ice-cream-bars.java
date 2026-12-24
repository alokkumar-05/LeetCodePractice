class Solution {
    public int maxIceCream(int[] costs, int coins) {
        Arrays.sort(costs);
        int iceCream=0;

        for(int cost: costs){
            if(cost>coins){
                return iceCream;
            }
            if(coins>=cost){
                iceCream++;
                coins=coins-cost;
            }
        }

        return iceCream;
    }
}