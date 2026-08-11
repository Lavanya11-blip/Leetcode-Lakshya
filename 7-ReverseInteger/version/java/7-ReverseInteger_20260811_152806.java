// Last updated: 11/08/2026, 15:28:06
1class Solution {
2    public int reverse(int x) {
3        int rev = 0;
4
5        while (x != 0) {
6            int digit = x % 10;
7            x /= 10;
8            if (rev > Integer.MAX_VALUE / 10 ||
9                (rev == Integer.MAX_VALUE / 10 && digit > 7)) {
10                return 0;
11            }
12
13            if (rev < Integer.MIN_VALUE / 10 ||
14                (rev == Integer.MIN_VALUE / 10 && digit < -8)) {
15                return 0;
16            }
17
18            rev = rev * 10 + digit;
19        }
20
21        return rev;
22    }
23
24        
25    
26}