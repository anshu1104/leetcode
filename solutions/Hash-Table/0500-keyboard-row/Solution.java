class Solution {

    public String[] findWords(String[] words) {
        String row1 = "qwertyuiop";
        String row2 = "asdfghjkl";
        String row3 = "zxcvbnm";

        ArrayList<String> ans = new ArrayList<>();
        for(String word : words) {
            String lower = word.toLowerCase();
            boolean r1 = true;
            boolean r2 = true;
            boolean r3 = true;
            for(char ch : lower.toCharArray()) {
                if(!row1.contains(ch + "")) {
                    r1 = false;
                }
                if(!row2.contains(ch + "")) {
                    r2 = false;
                }
                if(!row3.contains(ch + "")) {
                    r3 = false;
                }
            }
            if(r1 || r2 || r3) {
                ans.add(word);
            }
        }
        return ans.toArray(new String[0]);
    }
}