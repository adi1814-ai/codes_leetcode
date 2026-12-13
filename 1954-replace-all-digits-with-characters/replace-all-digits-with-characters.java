class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();
        
        for (int i = 1; i < arr.length; i += 2) {
            int shiftBy = arr[i] - '0';
            arr[i] = (char) (arr[i - 1] + shiftBy);
        }
        
        return new String(arr);
    }
}