// class Solution {
//     public List<String> letterCombinations(String digits) {
        
//         List<String> result = new ArrayList<>();
//         if(digits.length() == 0) return result;
        
//         String[] map = {
//             "", "", "abc", "def", "ghi",
//             "jkl", "mno", "pqrs", "tuv", "wxyz"
//         };
        
//         result.add(""); // start with empty
        
//         for(char digit : digits.toCharArray()){
            
//             List<String> temp = new ArrayList<>();
//             String letters = map[digit - '0'];
            
//             for(String prev : result){
//                 for(char ch : letters.toCharArray()){
//                     temp.add(prev + ch);
//                 }
//             }
            
//             result = temp;
//         }
        
//         return result;
//     }
// }

class Solution {
    List<String> ans = new ArrayList<>();
    StringBuilder temp = new StringBuilder();

    String[] arr = {
        "", "", "abc", "def", "ghi",
        "jkl", "mno", "pqrs", "tuv", "wxyz"
    };

    public List<String> letterCombinations(String digits) {
        if (digits.length() == 0) return ans;

        BT(digits, 0);
        return ans;
    }

    void BT(String digits, int start) {

        // Base case
        if (start == digits.length()) {
            ans.add(temp.toString());
            return;
        }

        int num = digits.charAt(start) - '0';
        String letters = arr[num];

        for (int i = 0; i < letters.length(); i++) {

            // Pick
            temp.append(letters.charAt(i));

            // Recursion
            BT(digits, start + 1);

            // Backtrack
            temp.deleteCharAt(temp.length() - 1);
        }
    }
}