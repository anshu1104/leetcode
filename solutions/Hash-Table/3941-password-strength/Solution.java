class Solution {
    public int passwordStrength(String password) {
        int a = password.length();
        Set<Character> set = new HashSet<>();
        for (int i=0; i<a; i++) {
            set.add(password.charAt(i));
        }

        int ans = 0;
        for (char ch: set) {
             if (Character.isLowerCase(ch)) {
                ans += 1;

            } else if (Character.isUpperCase(ch)) {
                ans += 2;

            } else if (Character.isDigit(ch)) {
                ans += 3;

            } else {
                ans += 5;
            }
        }

        return ans;
    }
}