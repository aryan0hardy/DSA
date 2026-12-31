
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        Arrays.sort(freq);

        int deletions = 0;
        int distinct = 0;

        for (int f : freq) {
            if (f > 0) distinct++;
        }

        for (int f : freq) {
            if (distinct <= k) break;

            if (f > 0) {
                deletions += f;
                distinct--;
            }
        }

        return deletions;
    }
}
