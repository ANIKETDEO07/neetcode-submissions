class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length())
             return false;
        StringBuilder str = new StringBuilder(t);
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            for (int j = 0; j < str.length(); j++) {
                char ch2 = str.charAt(j);
                if (ch == ch2) {
                    str.deleteCharAt(j);
                    break;
                }
            }
        }
        System.out.println(str);
        if (str.length() == 0)
            return true;
        return false;
    }
}
