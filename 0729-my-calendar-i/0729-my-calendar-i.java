class MyCalendar {
    List<List<Integer>> st;
    
    public MyCalendar() {
        st = new ArrayList<>();
    }
    
    public boolean book(int startTime, int endTime) {
        int si = 0, ei = st.size()-1;

        while(si <= ei) {
            int mid = si + (ei - si)/2;
            
            if(st.get(mid).get(1) <= startTime) {
                si = mid + 1;
            } else if(st.get(mid).get(0) >= endTime) {
                ei = mid - 1;
            } else {
                return false;
            }
        }

        List<Integer> list = new ArrayList<>();
        list.add(startTime);
        list.add(endTime);
        st.add(si, list);

        return true;
    }
}

/**
 * Your MyCalendar object will be instantiated and called as such:
 * MyCalendar obj = new MyCalendar();
 * boolean param_1 = obj.book(startTime,endTime);
 */