class Solution {
    public String replaceDigits(String s) {
        char[] ans = s.toCharArray();

        int len = s.length();
        for (int i = 1; i < len; i += 2) {
            ans[i] = shift(ans[i - 1], ans[i]);
        }

        return new String(ans);
    }

    private char shift(char ch, char digit) {
        int count = digit - '0';

        return (char) (ch + count);
    }
}
