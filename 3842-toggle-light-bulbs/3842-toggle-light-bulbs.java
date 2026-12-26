class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[101];
        List<Integer> list = new ArrayList<>();

        for(int i=0;i<bulbs.size();i++) {
            int idx = bulbs.get(i);
            if(arr[idx] == 0) {
                arr[idx] = 1;
            } else {
                arr[idx] = 0;
            }
        }

        for(int i=1;i<arr.length;i++) {
            if(arr[i] == 1) {
                list.add(i);
            }
        }

        return list;
    }
}