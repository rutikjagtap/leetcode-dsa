class Solution {
    public int secondHighest(String s) {
        int maxnum = -1;
        int secmax = -1;

        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch >='0' && ch <='9'){
                int digit = ch - '0';
                if(digit > maxnum){
                    secmax = maxnum;
                    maxnum = digit;
                }
                else if(digit < maxnum && digit > secmax){
                    secmax = digit;
                }
            }
        }
        return secmax;
    }
}