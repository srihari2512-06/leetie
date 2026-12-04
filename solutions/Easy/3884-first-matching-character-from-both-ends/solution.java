// ──────────────────────────────────────────────────
// Problem  : 3884. First Matching Character From Both Ends
// Difficulty: Easy
// Tags     : Two Pointers, String
// Link     : https://leetcode.com/problems/first-matching-character-from-both-ends/
// Runtime  : 1 ms (beats 81%)
// Memory   : 42764000 (beats 77%)
// Language : java
// Copyright: (c) 2026 srihari2512-06. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == s.charAt(n - i - 1)) {
                return i;
            }
        }
        return -1;
    }
}