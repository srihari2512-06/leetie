-- ──────────────────────────────────────────────────
-- Problem  : 1683. Invalid Tweets
-- Difficulty: Easy
-- Tags     : Database
-- Link     : https://leetcode.com/problems/invalid-tweets/
-- Runtime  : 642 ms (beats 63%)
-- Memory   : 0B (beats 100%)
-- Language : mysql
-- Copyright: (c) 2026 srihari2512-06. All rights reserved.
-- Synced by: leetie
-- ──────────────────────────────────────────────────

# Write your MySQL query statement below
select tweet_id
from Tweets 
where CHAR_LENGTH(content) > 15;