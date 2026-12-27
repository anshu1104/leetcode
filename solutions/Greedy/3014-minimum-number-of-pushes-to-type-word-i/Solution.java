public class Solution {
    public int minimumPushes(String word) {
        if (word.length() <= 8) {
            return word.length();
        }

        int count = 0;
        HashMap<Integer, Integer> ans = new HashMap<>();

        int assign = 2;
        for (char ch : word.toCharArray()) {
            if (assign > 9) {
                assign = 2;
            }

            ans.put(assign, ans.getOrDefault(assign, 0) + 1);
            count += ans.get(assign);
            assign++;
        }

        return count;
    }
}

// class Solution {
//     public int minimumPushes(String word) {
//         int n = word.length();
//         int ans = 0;

//         for (int i = 0; i < n; i++) {
//             ans += (i / 8) + 1;
//         }

//         return ans;
//     }
// }