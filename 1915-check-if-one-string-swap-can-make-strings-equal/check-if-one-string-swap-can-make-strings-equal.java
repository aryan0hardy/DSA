class Solution {
    public boolean areAlmostEqual(String s1, String s2) {
        int first = -1;
        int second = -1;
        int count = 0;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                count++;
                if (count == 1)
                    first = i;
                else if (count == 2)
                    second = i;
                else
                    return false; // we only need two mismatch to swap
            }
        }
        if (count == 0) {
            return true;
        } // no mismatch they are equal
        if (count == 1)
            return false;
        return s1.charAt(first) == s2.charAt(second) &&
                s1.charAt(second) == s2.charAt(first);
    }
}