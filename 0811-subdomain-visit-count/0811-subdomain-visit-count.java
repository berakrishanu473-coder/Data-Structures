class Solution {
    public List<String> subdomainVisits(String[] cpdomains) {
        int n = cpdomains.length;
        HashMap<String, Integer> map = new HashMap<>();
        List<String> list = new ArrayList<>();

        for(int i=0;i<n;i++) {
            String[] s1 = cpdomains[i].split(" ");
            int val = Integer.parseInt(s1[0]);

            // map.put(s1[1], s1[0]);
            String str = new String(s1[1]);

            while(str.contains(".")) {
                map.put(str, map.getOrDefault(str, 0) + val);
                int idx = str.indexOf(".");
                str = str.substring(idx + 1);
            }

            map.put(str, map.getOrDefault(str, 0) + val);
        }

        for(String s: map.keySet()) {
            StringBuilder str = new StringBuilder("");
            str.append(map.get(s));
            str.append(" ");
            str.append(s);

            list.add(str.toString());
        }

        return list;
    }
}