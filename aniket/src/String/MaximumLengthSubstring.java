package String;
/*
Given a string s, return the maximum length of a substring such that it contains at most two occurrences of each character.
Example 1:
Input: s = "bcbbbcba"
Output: 4
Explanation:

The following substring has a length of 4 and contains at most two occurrences of each character: "bcbbbcba".

 */
class MaximumLengthSubstring {
    public int maximumLengthSubstring(String s) {
        int[] freq = new int[26];
        int left = 0, right = 0, result = 0;

        while (right < s.length()) {
            int ind = (int) (s.charAt(right) - 'a');
            freq[ind]++;

            while (freq[ind] > 2 && left < s.length()) {
                freq[(int) (s.charAt(left) - 'a')]--;
                left++;
            }

            result = Math.max(result, right - left + 1);
            right++;
        }

        return result;
    }
}