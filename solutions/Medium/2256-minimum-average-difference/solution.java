// ──────────────────────────────────────────────────
// Problem  : 2256. Minimum Average Difference
// Difficulty: Medium
// Tags     : Array, Prefix Sum
// Link     : https://leetcode.com/problems/minimum-average-difference/
// Runtime  : 6 ms (beats 44%)
// Memory   : 92004000 (beats 79%)
// Language : java
// Copyright: (c) 2026 srihari2512-06. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long total = 0;
        for (int x : nums) total += x;
        long left = 0;
        long minDiff = Long.MAX_VALUE;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            left += nums[i];
            long leftAvg = left / (i + 1);
            long rightAvg = 0;
            if (i != n - 1) {
                rightAvg = (total - left) / (n - i - 1);
            }
            long diff = Math.abs(leftAvg - rightAvg);
            if (diff < minDiff) {
                minDiff = diff;
                ans = i;
            }
        }
        return ans;
    }
}