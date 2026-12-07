// ──────────────────────────────────────────────────
// Problem  : 2086. Minimum Number of Food Buckets to Feed the Hamsters
// Difficulty: Medium
// Tags     : String, Dynamic Programming, Greedy
// Link     : https://leetcode.com/problems/minimum-number-of-food-buckets-to-feed-the-hamsters/
// Runtime  : 11 ms (beats 14%)
// Memory   : 46588000 (beats 32%)
// Language : java
// Copyright: (c) 2026 srihari2512-06. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int minimumBuckets(String hamsters) {
        if (("H" + hamsters + "H").contains("HHH"))
            return -1;
        int n = hamsters.length();
        int count = n - hamsters.replace("H", "").length();
        int pairs = (n - hamsters.replace("H.H", "").length()) / 3;
        return count - pairs;
    }
}