class Solution {
    public int myAtoi(String s) {
        
        int n = s.length();

        int i = 0;

        //WhiteSpace
        while(i < n && s.charAt(i) == ' '){
            i++;
        }
        
        //Signedness
        int sign = 1;
        if(i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')){
            if(s.charAt(i) == '-')
                sign = -1;
            i++;
        }

        long result = 0;

        //Conversion
        while(i < n && Character.isDigit(s.charAt(i))){
            
            int digit = s.charAt(i) - '0';
            result = result * 10 + digit;

            //Rounding
            if(result * sign > Integer.MAX_VALUE)
                return Integer.MAX_VALUE;
            if(result * sign < Integer.MIN_VALUE)
                return Integer.MIN_VALUE;

            i++;
        }
        return (int)(result * sign);

    }
}