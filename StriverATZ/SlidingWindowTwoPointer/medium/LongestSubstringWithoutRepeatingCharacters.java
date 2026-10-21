package StriverATZ.SlidingWindowTwoPointer.medium;

import java.util.HashSet;

public class LongestSubstringWithoutRepeatingCharacters {
    public int lengthOfLongestSubstring(String s) {
        int max = 0, left = 0;
        HashSet<Character> hs = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            while (hs.contains(s.charAt(i)) && !hs.isEmpty()) {
                hs.remove(s.charAt(left));
                left++;
            }
            hs.add(s.charAt(i));
            max = Math.max(max, i - left +1);
        }
        return max;
    }
}
