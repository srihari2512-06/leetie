// ──────────────────────────────────────────────────
// Problem  : 1201. Ugly Number III
// Difficulty: Medium
// Tags     : Math, Binary Search, Combinatorics, Number Theory, Least Common Multiple, Euclidean Algorithm, Greatest Common Divisor, Inclusion-Exclusion Principle
// Link     : https://leetcode.com/problems/ugly-number-iii/
// Runtime  : 0 ms (beats 100%)
// Memory   : 41684000 (beats 53%)
// Language : java
// Copyright: (c) 2026 srihari2512-06. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    private long gcd(long x, long y) {
        return y == 0 ? x : gcd(y, x % y);
    }
    private long lcm(long x, long y) {
        return x / gcd(x, y) * y;
    }
    public int nthUglyNumber(int n, int a, int b, int c) {
        long A = a, B = b, C = c;
        long ab = lcm(A, B), ac = lcm(A, C), bc = lcm(B, C), abc = lcm(ab, C);
        long lo = 1, hi = 2000000000L;
        while (lo < hi) {
            long mid = lo + (hi - lo) / 2;
            long cnt = mid / A + mid / B + mid / C
                     - mid / ab - mid / ac - mid / bc
                     + mid / abc;
            if (cnt >= n) hi = mid;
            else lo = mid + 1;
        }
        return (int)lo;
    }
}