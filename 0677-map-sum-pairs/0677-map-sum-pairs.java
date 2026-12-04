class MapSum {
    HashMap<String, Integer> map;
    public MapSum() {
        map = new HashMap<>();
    }
    
    public void insert(String key, int val) {
        if(!map.containsKey(key)) {
            map.put(key, val);
        } else {
            map.put(key, val);
        }
    }
    
    public int sum(String prefix) {
        int s = 0;
        for(String key: map.keySet()) {
            if(key.startsWith(prefix)) {
                s += map.get(key);
            }
        }

        return s;
    }
}

/**
 * Your MapSum object will be instantiated and called as such:
 * MapSum obj = new MapSum();
 * obj.insert(key,val);
 * int param_2 = obj.sum(prefix);
 */