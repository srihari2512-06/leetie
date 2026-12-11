// ──────────────────────────────────────────────────
// Problem  : 3983. Subsequence After One Replacement
// Difficulty: Medium
// Tags     : Two Pointers, String
// Link     : https://leetcode.com/problems/subsequence-after-one-replacement/
// Runtime  : 13 ms (beats 91%)
// Memory   : 47116000 (beats 91%)
// Language : java
// Copyright: (c) 2026 srihari2512-06. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int a = 0, b = 0, n = s.length();

        for (char c : t.toCharArray()) {
            if (c == s.charAt(a)) a++;
            a = Math.max(a, b + 1);
            if (c == s.charAt(b)) b++;
            if (a == n) return true;
        }

        return false;
    }
}