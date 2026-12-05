-- ──────────────────────────────────────────────────
-- Problem  : 1148. Article Views I
-- Difficulty: Easy
-- Tags     : Database
-- Link     : https://leetcode.com/problems/article-views-i/
-- Runtime  : 413 ms (beats 78%)
-- Memory   : 0B (beats 100%)
-- Language : mysql
-- Copyright: (c) 2026 srihari2512-06. All rights reserved.
-- Synced by: leetie
-- ──────────────────────────────────────────────────

# Write your MySQL query statement below
select distinct author_id as id from Views where author_id = viewer_id order by author_id asc;