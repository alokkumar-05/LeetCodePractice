class Solution {
    public int wateringPlants(int[] plants, int capacity) {
        int n  = plants.length;
        int water  = capacity;
        int steps= 0;

        for(int i = 0 ; i<n ;i++){
            int req = plants[i];

            if(water>=req){
                steps+=1;
                water-=req;
            }
            else{
                steps=steps+(2*i+1);
                water=capacity;
                water-=req;
            }
        }
        return steps;
    }
}