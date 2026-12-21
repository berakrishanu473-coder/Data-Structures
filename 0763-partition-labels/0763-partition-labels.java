class Solution {
    public List<Integer> partitionLabels(String s) {
        List<Integer> list = new ArrayList<>();
        Set<Character> set = new HashSet<>();
        int i = 0, n = s.length();

        while(i < n) {
            char ch = s.charAt(i);

            int mx = s.lastIndexOf(ch);

            for(int k=i;k<=mx;k++) {
                mx = Math.max(mx, s.lastIndexOf(s.charAt(k)));
            }

            list.add(mx - i + 1);

            i = mx + 1;
        }

        return list;
    }
}