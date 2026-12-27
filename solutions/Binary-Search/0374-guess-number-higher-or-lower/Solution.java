 public class Solution extends GuessGame {
    public int guessNumber(int n) {
        int low = 1;
        int high = n;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int result = guess(mid);

            if (result == 0) {
                return mid; // correct guess
            } 
            else if (result == -1) {
                high = mid - 1; // mid is greater than picked number
            } 
            else {
                low = mid + 1; // mid is smaller than picked number
            }
        }
        return -1; // will never reach here
    }
}
