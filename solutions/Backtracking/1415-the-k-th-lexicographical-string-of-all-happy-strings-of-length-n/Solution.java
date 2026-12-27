class Solution {
    List<String> ans = new ArrayList<>();
    List<Character> temp = new ArrayList<>();
    public String getHappyString(int n, int k) {
        String s = "abc";
        BT(s, n);
        if (k > ans.size()) {
            return "";
        }
        return ans.get(k - 1);
    }
    void BT(String s, int n) {
        if (temp.size() == n) {
            StringBuilder sb = new StringBuilder();
            for (char ch : temp) {
                sb.append(ch);
            }
            ans.add(sb.toString());
            return;
        }

        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            // Skip adjacent duplicate
            if (!temp.isEmpty() && temp.get(temp.size() - 1) == ch) {
                continue;
            }
            // Choose
            temp.add(ch);
            // Explore
            BT(s, n);
            // Undo
            temp.remove(temp.size() - 1);
        }
    }
}