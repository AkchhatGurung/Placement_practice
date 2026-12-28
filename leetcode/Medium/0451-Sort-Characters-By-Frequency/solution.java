// LeetCode Problem: Sort Characters By Frequency
// Link: https://leetcode.com/problems/sort-characters-by-frequency/
// Difficulty: Medium
// Language: java

class Solution {
    public String frequencySort(String s) {
        int[] freq = new int[128];
        String ans = "";

       
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]++;
        }

        while (ans.length() < s.length()) {
            int max = 0;
            int index = 0;

            
            for (int i = 0; i < 128; i++) {
                if (freq[i] > max) {
                    max = freq[i];
                    index = i;
                }
            }

           
            for (int i = 0; i < max; i++) {
                ans += (char) index;
            }

            freq[index] = 0;
        }

        return ans;
    }
}