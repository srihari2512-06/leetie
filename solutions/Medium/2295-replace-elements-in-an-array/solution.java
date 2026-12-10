// ──────────────────────────────────────────────────
// Problem  : 2295. Replace Elements in an Array
// Difficulty: Medium
// Tags     : Array, Hash Table, Simulation
// Link     : https://leetcode.com/problems/replace-elements-in-an-array/
// Runtime  : 48 ms (beats 31%)
// Memory   : 144772000 (beats 22%)
// Language : java
// Copyright: (c) 2026 srihari2512-06. All rights reserved.
// Synced by: leetie
// ──────────────────────────────────────────────────

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
       HashMap<Integer,Integer>has=new HashMap<>();
       for(int i=0;i<nums.length;i++){
        has.put(nums[i],i);
       } 
       for(var oper:operations)
       {
        nums[has.get(oper[0])]=oper[1];
        has.put(oper[1],has.get(oper[0]));
       }
       return nums;
    }
}