class Solution {
    public int countDigits(int num) {
        int c=num;
        int co=0;
        while(c>0){
            int r = c%10;
            if(num%r==0){
                co++;
            }
            c=c/10;
        }
        return co;
    }
}