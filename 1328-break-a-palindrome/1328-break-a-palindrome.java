class Solution {
    public String breakPalindrome(String palindrome) {
        int n=palindrome.length();
        char[] ch=palindrome.toCharArray();
        if(n==1 ) return "";
        for(int i=0;i<n/2;i++){
            if(ch[i]!='a'){
                ch[i]='a';
                return new String(ch);
            }
        }ch[n-1]='b';
        return new String(ch);
        
    }
}