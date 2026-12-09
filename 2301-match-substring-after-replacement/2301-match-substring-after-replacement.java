class Solution {
    public boolean stringMatch(String s, String sub, HashMap<Character, Set<Character>> map) {
        for(int i=0;i<sub.length();i++) {
            if(s.charAt(i) == sub.charAt(i)) {
                continue;
            } else {
                if(!map.containsKey(sub.charAt(i))) {
                    return false;
                } else if(map.containsKey(sub.charAt(i))) {
                    if(!map.get(sub.charAt(i)).contains(s.charAt(i))) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character, Set<Character>> map = new HashMap<>();

        for(char[] arr: mappings) {
            if(!map.containsKey(arr[0])) {
                map.put(arr[0], new HashSet<>());
                map.get(arr[0]).add(arr[1]);
            } else {
                map.get(arr[0]).add(arr[1]);
            }
        }

        int n = s.length(), m = sub.length();

        for(int i=0;i<(n-m+1);i++) {
            if(stringMatch(s.substring(i, i+m), sub, map)) {
                return true;
            }
        }

        return false;
    }
}