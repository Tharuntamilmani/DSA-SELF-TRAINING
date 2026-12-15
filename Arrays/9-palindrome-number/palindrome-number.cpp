class Solution {
public:
    bool isPalindrome(int x) {
            if(x<0) return false;
            string k= to_string(x);
            int size=k.size();
            int start=0,end=size-1;
            while(start<end){
                if(k[start]!=k[end]) return false;
                start++;
                end--;
            }
            return true;
    }
};