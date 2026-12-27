class Solution {
    public int countCharacters(String[] words, String chars) {

        int ans = 0;

        for (String word : words) {

            StringBuilder sb = new StringBuilder(chars);
            boolean flag = true;

            for (int i = 0; i < word.length(); i++) {

                char ch = word.charAt(i);

                int index = sb.indexOf(String.valueOf(ch));

                if (index != -1) {
                    sb.deleteCharAt(index);
                } 
                else {
                    flag = false;
                    break;
                }
            }

            if (flag) {
                ans += word.length();
            }
        }

        return ans;
    }
}