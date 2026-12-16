class Solution {
    public int calPoints(String[] op) {
        List<Integer> list = new ArrayList<>();

        int num1 = Integer.parseInt(op[0]);
        list.add(num1);

        for(int i=1;i<op.length;i++) {
            int n = list.size();
            if(op[i].equals("+")) {
                int num = list.get(n-1) + list.get(n-2);
                list.add(num);
            } else if(op[i].equals("D")) {
                int num = list.get(n-1) * 2;
                list.add(num);
            } else if(op[i].equals("C")) {
                list.remove(n-1);
            } else {
                int num = Integer.parseInt(op[i]);
                list.add(num);
            }
        }

        int ans = 0;
        for(int num: list) {
            ans += num;
        }

        return ans;
    }
}