class Solution {
    public int numberOfSpecialChars(String word) {

        HashMap<Character, Integer> lowercase = new HashMap<>();
        HashMap<Character, Integer> uppercase = new HashMap<>();

        for(int i = 0; i < word.length(); i++) {

            char ch = word.charAt(i);

            if(Character.isLowerCase(ch)) {
                lowercase.put(ch, i);
            }
            else {
                char lower = Character.toLowerCase(ch);
                if(!uppercase.containsKey(lower)) {
                    uppercase.put(lower, i);
                }
            }
        }

        int count = 0;

        for(char ch : lowercase.keySet()) {

            if(uppercase.containsKey(ch) &&
               lowercase.get(ch) < uppercase.get(ch)) {

                count++;
            }
        }

        return count;
    }
}