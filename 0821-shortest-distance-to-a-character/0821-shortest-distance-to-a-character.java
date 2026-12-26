class Solution {
    public int[] shortestToChar(String s, char c) {
        int lastC = -s.length() - 1;
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[s.length()];
        
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != c) {
                st.push(i);
                continue;
            }
            while (!st.isEmpty()) {
                int idx = st.pop();
                ans[idx] = Math.min(idx - lastC, i - idx);
            }
            lastC = i;
        }
        while (!st.isEmpty()) {
            int idx = st.pop();
            ans[idx] = idx - lastC;
        }
        return ans;
    }
}