class Solution {
    public String reverseWords(String s) {
        StringBuilder sb = new  StringBuilder();
        String[] arr = s.split(" ");

        for (int i = 0; i < arr.length; i++) {
            arr[i] = new StringBuilder(arr[i]).reverse().toString();
        }
        String ans = String.join(" ", arr);
        return ans;
    }
}