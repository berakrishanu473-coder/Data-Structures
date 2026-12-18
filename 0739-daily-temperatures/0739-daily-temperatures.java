class Solution {
    public class Pair {
        int val;
        int idx;

        public Pair(int v, int i) {
            this.val = v;
            this.idx = i;
        }
    }
    public int[] dailyTemperatures(int[] temp) {
        int n = temp.length;
        Stack<Pair> st = new Stack<>();
        int[] ans = new int[n];
        ans[n-1] = 0;
        st.push(new Pair(temp[n-1], n-1));

        for(int i=n-2;i>=0;i--) {
            while(st.size() > 0 && st.peek().val <= temp[i]) {
                st.pop();
            }

            if(st.size() == 0) {
                ans[i] = 0;
            } else if(st.size() > 0 && st.peek().val > temp[i]) {
                ans[i] = st.peek().idx - i;
            }

            st.push(new Pair(temp[i], i));
        }

        return ans;
    }
}