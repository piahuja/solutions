class Solution {
    public int myAtoi(String s) {
        if(s.strip().length() == 0){
            return 0;
        }

        char c[] = s.strip().toCharArray();
        long result = 0;
        int sign = 1;
        int i = 0;

        if(c[i] == '-'){
            sign = -1;
            i++;
        }
        else if(c[i] == '+'){
            i++;
        }

        while(i < c.length && Character.isDigit(c[i])){
            result = result*10 + (c[i] - '0');
            i++;

            if(result * sign > Integer.MAX_VALUE)
                return Integer.MAX_VALUE;

            if(result * sign < Integer.MIN_VALUE)
                return Integer.MIN_VALUE;
            
        }
        return (int)result*sign;
    }
}