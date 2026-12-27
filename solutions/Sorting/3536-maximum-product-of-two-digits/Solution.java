// class Solution {
//     public int maxProduct(int n) {
//         int result=1;
//         while(n>0){
//             int last_digit = n%10;
//             result= last*result;
//             n=n/10;
//         }
//         return result;
//     }
// }
class Solution {
    public int maxProduct(int n) {
        int a = -1;
        int b = -1;

        while (n > 0) {
            int digit = n % 10; //5 //0

            if (digit >= a) { //5>=-1 0>5  6>5 5>=6
                b = a; /// -1 =-1 b=5 a=5
                a = digit; // a=5  a=6
            } else if (digit > b) {     // 5>-1  6>5 digit =6 
                b = digit; // b=5  b= 5
            }

            n /= 10; //
        }

        return a * b;
    }
}