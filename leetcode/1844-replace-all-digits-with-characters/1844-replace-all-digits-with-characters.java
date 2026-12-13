class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();


        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            char res = 0;
            if (Character.isDigit(c)) {
                res = shift(s.charAt(s.charAt(i)), c);
            }
            sb.append(res);
        }

        return sb.toString();
    }

    public char shift(char ch, char c) {
        return (char) (ch + 1);
    }
}