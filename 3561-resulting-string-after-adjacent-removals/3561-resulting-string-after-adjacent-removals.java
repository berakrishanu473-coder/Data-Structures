class Solution {
    public String resultingString(String s) {
        int n = s.length();

        Stack<Character> st = new Stack<>();

        for(int i=0;i<n;i++) {
            char ch = s.charAt(i);
            if(st.size() > 0 && (Math.abs(st.peek() - ch) == 1 || Math.abs(st.peek() - ch) == 25)) {
                st.pop();
            } else {
                st.push(ch);
            }
        }

        StringBuilder str = new StringBuilder("");
        while(!st.isEmpty()) {
            str.append(st.pop());
        }

        return str.reverse().toString();
    }
}