class Solution {
    public int minimumTeachings(int n, int[][] languages, int[][] friendships) {
        int m = languages.length;  // number of users

        // Step 1: Store each user's known languages in a set
        List<Set<Integer>> know = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            Set<Integer> set = new HashSet<>();
            for (int lang : languages[i]) {
                set.add(lang);
            }
            know.add(set);
        }

        // Step 2: Find problematic friendships
        Set<Integer> problemUsers = new HashSet<>();
        for (int[] f : friendships) {
            int u = f[0] - 1;  // convert to 0-index
            int v = f[1] - 1;
            Set<Integer> ku = know.get(u);
            Set<Integer> kv = know.get(v);

            // Check if they share at least one language
            boolean canCommunicate = false;
            for (int lang : ku) {
                if (kv.contains(lang)) {
                    canCommunicate = true;
                    break;
                }
            }

            // If no common language, mark them as problem users
            if (!canCommunicate) {
                problemUsers.add(u);
                problemUsers.add(v);
            }
        }

        // If no problem users → everyone can already communicate
        if (problemUsers.isEmpty()) {
            return 0;
        }

        // Step 3: Try each language and count how many users already know it
        int minTeach = Integer.MAX_VALUE;
        for (int lang = 1; lang <= n; lang++) {
            int count = 0;
            for (int u : problemUsers) {
                if (know.get(u).contains(lang)) {
                    count++;
                }
            }
            // Users to teach = total problem users - those who already know this lang
            minTeach = Math.min(minTeach, problemUsers.size() - count);
        }

        return minTeach;
    }
}
// nhi samjh aa raha 