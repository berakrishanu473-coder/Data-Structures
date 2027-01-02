class Solution {
    public int secondHighest(String s) {
        List<Integer> list = new ArrayList<>();

        for(int i=0;i<s.length();i++) {
            char ch = s.charAt(i);
            if(ch >= '0' && ch <= '9') {
                if(!list.contains(ch - '0')) {
                    list.add(ch - '0');
                }
            }
        }

        Collections.sort(list);

        return list.size() > 1 ? list.get(list.size() - 2) : -1;
    }
}