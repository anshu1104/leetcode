// class Solution {
//     public boolean isPowerOfThree(int n) {
//         if(n!=3) {
//             return false;
//         }
//         if(n%3==0) return true;
//         return true;
//     }
// }
class Solution {
    boolean found = false;

    public boolean isPowerOfThree(int n) {
        found = false;
        REC(n);
        return found;
    }

    void REC(int n) {
        if (n == 1) {
            found = true;
            return;
        }

        if (n <= 0 || n % 3 != 0) {
            return;
        }

        REC(n / 3);
    }
}