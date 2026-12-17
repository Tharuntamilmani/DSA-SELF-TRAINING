class Solution {
    public boolean check(String s){
        int i=0;
        int j=s.length()-1;
        while(i<j){
            if(s.charAt(i)!=s.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
    public boolean isPalindrome(String s) {
        StringBuilder k = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char c = s.charAt(i);
            if(Character.isLetter(c) || Character.isDigit(c)){
                k.append(s.charAt(i));
            }
        }
        String l = k.toString().toLowerCase();
        return check(l);
    }
}