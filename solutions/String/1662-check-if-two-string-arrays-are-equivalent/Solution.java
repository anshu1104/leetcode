class Solution {
    public boolean arrayStringsAreEqual(String[] word1, String[] word2) {
        StringBuilder sb = new StringBuilder();
            for (String w : word1) {
                sb.append(w);
            }
             String sentence1 = sb.toString();
        StringBuilder sb2 = new StringBuilder();
            for (String a : word2) {
                sb2.append(a);
            }
            String sentence2 = sb2.toString();
        if(sentence1.equals(sentence2)) return true;
        
        else{
            return false;
        }
    }
}