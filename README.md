# Java_DSA_Practice

Personal practice repository for **Core Java, Data Structures & Algorithms (LeetCode), Backend Foundations, and Web Development** — organized by topic and date (`TopicName_YYYY_MM_DD`).

## Folder Structure
- `01-core-java/` — Core Java, Memory Model, `StringBuilder`, OOP, Packages, Exceptions
- `02-collections-modern-java/` — Collections Framework, Generics, Lambdas & Streams
- `03-dsa-leetcode/` — LeetCode problem solutions with time/space complexity notes
- `04-backend-foundations/` — File I/O, Maven, JUnit, Concurrency, SQL/JDBC
- `05-projects/` — Progressive CLI & Full-Stack Java projects
- `06-web-dev/` — HTML5, CSS3, and JavaScript practice builds

## Solved LeetCode Log
| Date | # | Problem | Approach | Complexity |
| :--- | :--- | :--- | :--- | :--- |
| 2026-04-22 | 26 | [Remove Duplicates from Sorted Array](03-dsa-leetcode/LC0026_RemoveDuplicatesFromSortedArray_2026_04_22.java) | In-place Two-Pointer (`newIndex`) | `O(n)` Time / `O(1)` Space |
| 2026-11-25 | 414 | [Third Maximum Number](03-dsa-leetcode/LC0414_ThirdMaximumNumber_2026_11_25.java) | Single-pass `Long.MIN_VALUE` trackers | `O(n)` Time / `O(1)` Space |
| 2026-12-24 | 1768 | [Merge Strings Alternately](03-dsa-leetcode/LC1768_MergeStringsAlternately_2026_12_24.java) | Single-loop pre-sized `StringBuilder` | `O(n + m)` Time / `O(n + m)` Space |
| 2026-12-27 | 1603 | [Design Parking System](03-dsa-leetcode/LC1603_DesignParkingSystem_2026_12_27.java) | Encapsulated `int[]` slot array + post-decrement | `O(1)` Time / `O(1)` Space |
| 2026-12-28 | 121 | [Best Time to Buy and Sell Stock](03-dsa-leetcode/LC0121_BestTimeToBuyAndSellStock_2026_12_28.java) | Single-pass running `minPrice` tracker | `O(n)` Time / `O(1)` Space |
| 2026-12-29 | 283 | [Move Zeroes](03-dsa-leetcode/LC0283_MoveZeroes_2026_12_29.java) | Single-pass Two-Pointer (`insertPosition`) | `O(n)` Time / `O(1)` Space |
| 2026-12-30 | 268 | [Missing Number](03-dsa-leetcode/LC0268_MissingNumber_2026_12_30.java) | Gauss summation formula (`n*(n+1)/2 - sum`) | `O(n)` Time / `O(1)` Space |
| 2026-12-31 | 125 | [Valid Palindrome](03-dsa-leetcode/LC0125_ValidPalindrome_2026_12_31.java) | Pure ASCII Two Pointers (`V1` 9ms → `V4` 2ms / 99.70%) | `O(n)` Time / `O(1)` Space |
