// class Solution {
//     public int nthUglyNumber(int n, int a, int b, int c) {
//        HashSet<Integer> set = new HashSet<>();
//        for(int i=1;i<=n;i++){
//         set.add(a*i);
//         set.add(b*i);
//         set.add(c*i);
//        }
//       ArrayList<Integer> sortedList = new ArrayList<>(set);
//         Collections.sort(sortedList);
//        return sortedList.get(n-1);
//     }
// }
class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long left = 1;
        long right = 2_000_000_000L; 
        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ac = lcm(a, c);
        long abc = lcm(ab, c);

        while (left < right) {
            long mid = left + (right - left) / 2;

            long count = (mid/a)+(mid/b)+(mid/c)-(mid/ab)-(mid/bc)-(mid/ac)+(mid/abc);

            if (count >= n) {
                right = mid;
            } else {
                left = mid + 1;
            }
        }
        return (int) left;
    }
    private long gcd(long x, long y) {
        while (y != 0) {
            long temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }
    private long lcm(long x, long y) {
        return (x / gcd(x, y)) * y; // Pehle divide taaki multiply mein overflow na ho
    }
}