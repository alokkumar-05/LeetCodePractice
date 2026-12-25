class Solution {
    public int minSetSize(int[] arr) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for (int num : arr) {
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        // 2. Store frequencies in a list and sort descending
        List<Integer> freqs = new ArrayList<>(freqMap.values());
        freqs.sort(Collections.reverseOrder());

        // 3. Remove highest frequencies until at least half of arr is removed
        int removed = 0;
        int setSize = 0;
        int half = arr.length / 2;

        for (int freq : freqs) {
            removed += freq;
            setSize++;
            if (removed >= half) {
                return setSize;
            }
        }

        return setSize;
    }
}