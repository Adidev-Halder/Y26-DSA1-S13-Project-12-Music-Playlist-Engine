Course: DSA-1 (26SC1203E)

Domain: Media & Entertainment

Music streaming platforms manage large listening histories and dynamic playback queues where fast, memory-conscious operations are essential. TuneLoop models these core operations using foundational data structures and algorithms implemented in Java 11. This submission covers the first two milestones of the engine:

Module 1 — Most Played Song (Hashing / Counting & Big-O):

Given an array of song IDs representing a user's listening history, this module determines the most frequently played song, its total play count, and the number of distinct songs played. It implements an arrays-first count-array approach alongside a collection-based HashMap version to handle sparse or large song IDs, both achieving O(n) time complexity. On the reference dataset [4, 2, 4, 7, 9, 2, 4, 7], it accurately outputs most frequent=4 (count 3), distinct=4.

Module 2 — Party Elimination Game (Recursion):

This module simulates a Josephus-style circular elimination round over n songs where every k-th song is removed until one remains. Rather than repeatedly mutating a list or array, it uses the recursive Josephus recurrence relation to compute the surviving song position directly in O(n) time. For the reference input n = 7, k = 3, it produces the expected winner 4.

Both modules are coordinated by a central Main runner inside the standard src/ and bin/ project layout, ensuring modular separation, Java 11 compatibility, and automated verification against the course's worked examples and edge cases.