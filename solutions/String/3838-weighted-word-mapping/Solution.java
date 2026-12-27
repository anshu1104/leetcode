class Solution {
    public String mapWordWeights(String[] words, int[] weights) {
        String ans = "";

        for (String word : words) {
            int sum = 0;

            for (char ch : word.toCharArray()) {
                sum = sum + weights[ch - 'a'];
            }

            int rem = sum % 26;
            char mapped = (char) ('z' - rem);

            ans = ans + mapped;
        }

        return ans;
    }
}