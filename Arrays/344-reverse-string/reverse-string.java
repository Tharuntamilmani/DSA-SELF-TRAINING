class Solution {
    public void recheck (char[] s ,int st,int en){
        if(st>=en){
            return;
        }
        char c = s[en];
        s[en] = s[st];
        s[st]=c;
        recheck(s,st+1,en-1);
    }
    public void reverseString(char[] s) {
        int st=0,en=s.length-1;
        recheck(s,st,en);
    }
}