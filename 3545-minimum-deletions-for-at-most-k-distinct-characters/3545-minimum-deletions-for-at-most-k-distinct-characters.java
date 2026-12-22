
import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        Arrays.sort(freq);

        int deletions = 0;
        int distinct = 0;

        for (int count : freq) {
            if (count > 0) {
                distinct++;
            }
        }

        int remove = distinct - k;

        for (int i = 0; i < remove; i++) {
            deletions += freq[i + (26 - distinct)];
        }

        return deletions;
    }
}
