class Solution {
    public class Pair implements Comparable<Pair> {
        String val;
        int count;

        public Pair(String v, int c) {
            this.val = v;
            this.count = c;
        }

        @Override
        public int compareTo(Pair p2) {
            if(this.count != p2.count) {
                return p2.count - this.count;
            }
            return this.val.compareTo(p2.val);
        }
    }
    public List<String> topKFrequent(String[] words, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        PriorityQueue<Pair> pq = new PriorityQueue<>();
        List<String> ans = new ArrayList<>();

        for(String word: words) {
            map.put(word, map.getOrDefault(word, 0) + 1);
        }

        for(String key: map.keySet()) {
            pq.add(new Pair(key, map.get(key)));
        }

        while(k != 0) {
            Pair curr = pq.remove();
            ans.add(curr.val);
            k--;
        }

        return ans;
    }
}