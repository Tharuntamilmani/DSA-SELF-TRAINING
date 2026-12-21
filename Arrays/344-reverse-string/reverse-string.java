class Solution {
    public void reverseString(char[] s) {
        int st=0,en=s.length-1;
        while(st<en){
            char ch = s[en];
            s[en]=s[st];
            s[st]=ch;
            st++;
            en--;
        }
    }
}