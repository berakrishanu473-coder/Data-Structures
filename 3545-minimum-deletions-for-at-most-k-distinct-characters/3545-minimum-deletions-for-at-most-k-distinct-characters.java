class Solution {
    public class Pair implements Comparable<Pair> {
        char val;
        int count;

        public Pair(char v, int c) {
            this.val = v;
            this.count = c;
        }

        @Override
        public int compareTo(Pair p2) {
            return this.count - p2.count;
        }
    }
    public int minDeletion(String s, int k) {
        int n = s.length();
        Map<Character, Integer> map = new HashMap<>();
        PriorityQueue<Pair> pq = new PriorityQueue<>();

        for(int i=0;i<n;i++) {
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        for(char key: map.keySet()) {
            pq.add(new Pair(key, map.get(key)));
        }

        if(pq.size() <= k) {
            return 0;
        }

        int d = 0;
        while(pq.size() != k) {
            Pair curr = pq.remove();
            d += curr.count;
        }

        return d;
    }
}