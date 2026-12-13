class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        for(int i=1;i<arr.length;i++){
            if(Character.isDigit(arr[i])){
                int shift = arr[i] -'0';
                arr[i] = (char)(arr[i-1] + shift);
            }
        }
        return String.valueOf(arr);
    }
}