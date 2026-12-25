class Solution {
    public void helper(String s, int idx, StringBuilder str, List<String> list) {
        if(idx == s.length()) {
            StringBuilder st = new StringBuilder(str);
            list.add(st.toString());
            return;
        }
        char ch = s.charAt(idx);
        if(ch >= '0' && ch <= '9') {
            str.append(ch);
            helper(s, idx+1, str, list);
            str.deleteCharAt(str.length() - 1);
        }

        if(ch >= 'A' && ch <= 'Z') {
            char c = (char) (ch + 32);
            str.append(ch);
            helper(s, idx+1, str, list);
            str.deleteCharAt(str.length() - 1);
            
            str.append(c);
            helper(s, idx+1, str, list);
            str.deleteCharAt(str.length() - 1);
        } else if(ch >= 'a' && ch <= 'z') {
            char c = (char) (ch - 32);
            str.append(ch);
            helper(s, idx+1, str, list);
            str.deleteCharAt(str.length() - 1);

            str.append(c);
            helper(s, idx+1, str, list);
            str.deleteCharAt(str.length() - 1);
        }
    }
    public List<String> letterCasePermutation(String s) {
        List<String> list = new ArrayList<>();
        StringBuilder str = new StringBuilder("");

        helper(s, 0, str, list);

        return list;
    }
}