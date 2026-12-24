class Solution {
    public boolean canThreePartsEqualSum(int[] arr) {
        int total = 0;
        for (int x : arr) {
            total += x;
        }
        if (total % 3 != 0) {
            return false;
        }

        int target = total / 3;
        int currentSum = 0;
        int partsFound = 0;

        for (int i = 0; i < arr.length; i++) {
            currentSum += arr[i];
            if (currentSum == target) {
                partsFound++;
                currentSum = 0;
                // Need at least one element left for the 3rd non-empty part
                if (partsFound == 2 && i < arr.length - 1) {
                    return true;
                }
            }
        }
        return false;
    }
}