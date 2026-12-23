
class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];

        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        long current = 0;
        long total = 0;

        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - 'a';

            current += i - last[ch];

            total += current;

            last[ch] = i;
        }

        return total;
    }
}
