class Solution {
    public boolean isPalindrome(int x) {
        int n = x;
        int result = 0;
        while(n > 0){
            int digit = n % 10;
            result = result* 10 + digit;
            n /= 10;
        }
        if(result == x)
            return true;
        else
            return false;
    }
}