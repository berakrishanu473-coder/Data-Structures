class Solution {
    public boolean newNum(int num) {
        int y = num;
        boolean b = false;

        while(y != 0) {
            int rem = y % 10;

            if(rem == 3 || rem == 4 || rem == 7) {
                b = false;
                break;
            } else if(rem == 2 || rem == 5 || rem == 6 || rem == 9) {
                b = true;
            }

            y = y / 10;
        }

        return b;
    }
    public int rotatedDigits(int n) {
        int c = 0;
        for(int i=1;i<=n;i++) {
            if(newNum(i)) {
                c++;
            }
        }

        return c;
    }
}