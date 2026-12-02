import java.util.HashMap;
public class LongestSubstringWithAtMostKDistinctCharacters {
    public int longestKSubstr(String s, int k) {
        int left = 0, right = 0;
        int max = -1;
        HashMap<Character, Integer> hm = new HashMap<>();

        while (right < s.length()) {
            char temp = s.charAt(right);
            hm.put(temp, hm.getOrDefault(temp, 0) + 1);
            while (hm.size() > k) {
                char ch = s.charAt(left);
                hm.put(ch, hm.get(ch) - 1);
                if (hm.get(ch) == 0) {
                    hm.remove(ch);
                }
                left++;
            }
            if (hm.size() <= k) {
                max = Math.max(max, right - left + 1);
            }
            right++;
        }

        return max;
    }
}

