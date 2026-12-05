// ──────────────────────────────────────────────────
// Problem  : 3561. Resulting String After Adjacent Removals
// Difficulty: Medium
// Tags     : String, Stack, Simulation
// Link     : https://leetcode.com/problems/resulting-string-after-adjacent-removals/
// Runtime  : 79 ms (beats 92%)
// Memory   : 47832000 (beats 57%)
// Language : java
// Copyright: (c) 2026 srihari2512-06. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    private boolean areConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }

    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int len = sb.length();
            if (len > 0 && areConsecutive(sb.charAt(len - 1), c)) {
                sb.deleteCharAt(len - 1);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}