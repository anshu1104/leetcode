class Solution {
    public String reverseOnlyLetters(String s) {
        char ch []= s.toCharArray();
        StringBuilder sb = new StringBuilder();
        char arr[]= new char[s.length()];
        int l=0;
        int r=s.length()-1;
        while(l<r){
            if(Character.isLetter(ch[l]) && Character.isLetter(ch[r])){
                swap(ch,l,r);
                 l++;
                 r--;
            }else if (!Character.isLetter(ch[l])) {
                l++;
            } else {
                r--;
            }
           
        }
        return new String(ch);

        
    }
    void swap(char[] ch, int l, int r) {
        char temp = ch[l];
        ch[l] = ch[r];
        ch[r] = temp;
    }
}