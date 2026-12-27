class Solution {
    public String replaceDigits(String s) {
        char arr[]= s.toCharArray();
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i=i+2){
            sb.append(arr[i]);
            if(i+1 < s.length()){
            int n = arr[i + 1] - '0';
            char a = shift(arr[i],n);
            sb.append(a);
            }
        }
        return sb.toString();
    }
    public static  char shift(char ch,int n){
        char ans = (char)(ch + n);
        return ans;

    }
}