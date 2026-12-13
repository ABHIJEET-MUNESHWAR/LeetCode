class Solution {
    public String replaceDigits(String s) {

        char[] chars = s.toCharArray();
        int length = s.length();
        for (int i = 1; i < length; i += 2) {
            chars[i] = (char) (chars[i - 1] + chars[i] - '0');
        }
        return String.valueOf(chars);
    }
}