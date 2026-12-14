class Solution {
    public List<Integer> selfDividingNumbers(int l, int r) {
        List<Integer> list = new ArrayList<>();

        for(int i=l;i<=r;i++) {
            int t = i;

            while(t != 0) {
                int d = t % 10;

                if(d == 0) break;

                if(i % d == 0) t = t / 10;
                else break;
            }

            if(t == 0) {
                list.add(i);
            }
        }

        return list;
    }
}