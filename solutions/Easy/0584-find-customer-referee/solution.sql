-- ──────────────────────────────────────────────────
-- Problem  : 584. Find Customer Referee
-- Difficulty: Easy
-- Tags     : Database
-- Link     : https://leetcode.com/problems/find-customer-referee/
-- Runtime  : 535 ms (beats 59%)
-- Memory   : 0B (beats 100%)
-- Language : mysql
-- Copyright: (c) 2026 srihari2512-06. All rights reserved.
-- Synced by: leetie
-- ──────────────────────────────────────────────────

# Write your MySQL query statement below
select name from Customer where referee_id!=2 or referee_id is null;