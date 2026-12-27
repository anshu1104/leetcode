// class Solution {
//     public boolean judgeCircle(String moves) {
//        if (moves.length() % 2 != 0) {
//         return false;
//     }
//     for (int i = 0; i < moves.length(); i += 2) {

//         char first = moves.charAt(i);
//         char second = moves.charAt(i + 1);

//         boolean valid =
//                 (first == 'U' && second == 'D') || (first == 'D' && second == 'U') ||
//                 (first == 'R' && second == 'L') || (first == 'L' && second == 'R');

//         if (!valid) {
//             return false;
//         }
//     }

//     return true;
//     }
// }

 class Solution {
    public boolean judgeCircle(String moves) {
        int up = 0;
        int down = 0;
        int left = 0;
        int right = 0;

        for (char move : moves.toCharArray()) {

            if (move == 'U') up++;
            else if (move == 'D') down++;
            else if (move == 'L') left++;
            else if (move == 'R') right++;
        }

        return up == down && left == right;
    }
}            