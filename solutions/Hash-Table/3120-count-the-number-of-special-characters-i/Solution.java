class Solution {
    public int numberOfSpecialChars(String word) {

        HashSet<Character> lowercase = new HashSet<>();
        HashSet<Character> uppercase = new HashSet<>();

        int a = word.length();

        for(int i = 0; i < a; i++) {

            char ch = word.charAt(i);

            if(Character.isLowerCase(ch)) {
                lowercase.add(ch);
            }

            if(Character.isUpperCase(ch)) {
                uppercase.add(ch);
            }
        }

        int count = 0;

        for(char ch : lowercase) {

            if(uppercase.contains(Character.toUpperCase(ch))) {
                count++;
            }
        }

        return count;
    }
}