class Solution {
    public int newNum(int num) {
        int y = num;
        StringBuilder str = new StringBuilder("");
        while(y != 0) {
            int rem = y % 10;
            if(rem == 0 || rem == 1 || rem == 8) {
                str.append(rem);
            } else if(rem == 2) {
                str.append(5);
            } else if(rem == 5) {
                str.append(2);
            } else if(rem == 6) {
                str.append(9);
            } else if(rem == 9) {
                str.append(6);
            } else {
                return num;
            }

            y = y / 10;
        }

        return Integer.parseInt(str.reverse().toString());
    }
    public int rotatedDigits(int n) {
        int c = 0;
        for(int i=1;i<=n;i++) {
            if(i != newNum(i)) {
                c++;
            }
        }

        return c;
    }
}