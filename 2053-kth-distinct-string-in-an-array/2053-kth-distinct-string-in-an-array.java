class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String, Integer> map = new LinkedHashMap<>();
        List<String> list = new ArrayList<>();
        // int num = 0;

        for(String str: arr) {
            if(!map.containsKey(str)) {
                map.put(str, 1);
            } else {
                map.put(str, map.get(str) + 1);
            }
        }

        for(String s: map.keySet()) {
            if(map.get(s) == 1) {
                list.add(s);
            }
        }

        if(k > list.size()) {
            return "";
        }

        int i = 1;
        for(String s: list) {
            if(i == k) {
                return s;
            }
            i++;
        }

        return "";
    }
}