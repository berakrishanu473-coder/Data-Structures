class MagicDictionary {
    HashSet<String> set;
    public MagicDictionary() {
        set = new HashSet<>();
    }
    
    public void buildDict(String[] dict) {
        for(String s: dict) {
            set.add(s);
        }
    }
    
    public boolean search(String sw) {
        int n = sw.length();
        for(String s: set) {
            if(s.length() != n) {
                continue;
            } else {
                int k = 0;
                for(int i=0;i<n;i++) {
                    if(sw.charAt(i) != s.charAt(i)) {
                        k++;
                    }
                }

                if(k == 1) {
                    return true;
                }
            }
        }

        return false;
    }
}

/**
 * Your MagicDictionary object will be instantiated and called as such:
 * MagicDictionary obj = new MagicDictionary();
 * obj.buildDict(dictionary);
 * boolean param_2 = obj.search(searchWord);
 */