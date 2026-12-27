import java.util.*;

class Solution {
    public boolean isIsomorphic(String s, String t) {
        
        if (s.length() != t.length()) return false;
        
        // better variable names
        HashMap<Character, Character> sToTMap = new HashMap<>();
        HashMap<Character, Character> tToSMap = new HashMap<>();
        
        for (int i = 0; i < s.length(); i++) {
            char sChar = s.charAt(i);
            char tChar = t.charAt(i);
            
            // check s -> t mapping
            if (sToTMap.containsKey(sChar)) {
                if (sToTMap.get(sChar) != tChar) return false;
            } else {
                sToTMap.put(sChar, tChar);
            }
            
            // check t -> s mapping
            if (tToSMap.containsKey(tChar)) {
                if (tToSMap.get(tChar) != sChar) return false;
            } else {
                tToSMap.put(tChar, sChar);
            }
        }
        
        return true;
    }
}