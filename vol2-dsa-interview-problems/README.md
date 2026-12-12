# DSA Interview Problems

Companion code for Chapter 5, "DSA & Coding Interview Mastery." All 47 problems from the chapter, each as a small class with a brute-force and/or optimized solution, proven correct by a matching JUnit 5 test class.

**This module intentionally does not follow this repo's usual "small Spring Boot REST app per topic" pattern.** There is no web layer, no port, and no `curl.sh`. Algorithm-correctness content is better served by JUnit tests that exercise a solution against several inputs (including edge cases) and assert exact expected output than by a single curl example hitting a running server — a test suite is a more rigorous and more idiomatic way to prove an algorithm is correct than a manually-inspected HTTP response. The `pom.xml` still inherits from `spring-boot-starter-parent` purely for consistent dependency-version management across the repo; its only dependency is `spring-boot-starter-test` (JUnit 5 + AssertJ), and there is no `spring-boot-maven-plugin` since nothing here boots a server.

## Part 2: Arrays & Strings

| Problem | Package | Pattern |
| --- | --- | --- |
| `TwoSum` | `arrays` | Hashmap complement lookup |
| `BestTimeToBuyAndSellStock` | `arrays` | Running minimum |
| `MaximumSubarray` | `arrays` | Kadane's algorithm |
| `MoveZeroes` | `arrays` | In-place insert pointer |
| `RotateArray` | `arrays` | Three-reversal trick |
| `TrappingRainWater` | `arrays` | Two pointers with running max |
| `MergeIntervals` | `arrays` | Sort then greedy sweep |
| `ValidParentheses` | `arrays` | Stack matching |
| `ProductOfArrayExceptSelf` | `arrays` | Prefix/suffix sweep |
| `LongestSubstringWithoutRepeatingCharacters` | `arrays` | Sliding window |
| `ValidAnagram` | `arrays` | Frequency counting |
| `LongestCommonPrefix` | `arrays` | Sort, compare first/last |

## Part 3: Hashing & Two Pointers

| Problem | Package | Pattern |
| --- | --- | --- |
| `GroupAnagrams` | `hashing` | Canonical-key hashmap bucketing |
| `LongestPalindromicSubstring` | `hashing` | Expand around center |
| `LongestConsecutiveSequence` | `hashing` | HashSet, only expand from true starts |
| `SortColors` | `hashing` | Dutch National Flag three-way partition |
| `ThreeSum` | `hashing` | Sort + fix one + two pointers |
| `FourSum` | `hashing` | Sort + fix two + two pointers |
| `TopKFrequentElements` | `hashing` | Min-heap of size k |

## Part 4: Stacks, Queues & Linked Lists

| Problem | Package | Pattern |
| --- | --- | --- |
| `MinStack` | `linkedstructures` | Auxiliary min-tracking stack |
| `EvaluateReversePolishNotation` | `linkedstructures` | Postfix evaluation via stack |
| `SlidingWindowMaximum` | `linkedstructures` | Monotonic decreasing deque |
| `MyQueue` | `linkedstructures` | FIFO from two LIFO stacks |
| `ReverseLinkedList` | `linkedstructures` | Iterative pointer reversal |
| `DetectCycleLinkedList` | `linkedstructures` | Floyd's tortoise and hare |
| `MergeTwoSortedLists` | `linkedstructures` | Dummy-head merge |
| `PalindromeLinkedList` | `linkedstructures` | Find middle, reverse, compare |
| `RemoveNthNodeFromEndOfList` | `linkedstructures` | Two pointers with a fixed gap |
| `LRUCache` | `linkedstructures` | HashMap + doubly linked list |

## Part 5: Trees, Graphs & Recursion/Backtracking

| Problem | Package | Pattern |
| --- | --- | --- |
| `InvertBinaryTree` | `treesgraphs` | Recursive swap |
| `LevelOrderTraversal` | `treesgraphs` | BFS with a queue |
| `LowestCommonAncestorBinaryTree` | `treesgraphs` | Return info up the call stack |
| `DiameterOfBinaryTree` | `treesgraphs` | Height recursion with a running max side effect |
| `SymmetricTree` | `treesgraphs` | Two-argument mirror recursion |
| `Subsets` | `treesgraphs` | Backtracking: choose, explore, un-choose |
| `Permutations` | `treesgraphs` | Backtracking with a "used" check |
| `WordSearch` | `treesgraphs` | DFS + backtracking on a grid |
| `NQueens` | `treesgraphs` | Constraint-satisfaction backtracking |
| `GraphConnectedComponentsAndCycleDetection` | `treesgraphs` | Union-Find and 3-color DFS |

## Part 6: Dynamic Programming & Greedy

| Problem | Package | Pattern |
| --- | --- | --- |
| `ClimbingStairs` | `dynamicprogramming` | 1-D DP (Fibonacci recurrence) |
| `HouseRobber` | `dynamicprogramming` | 1-D "choose or skip" DP |
| `CoinChange` | `dynamicprogramming` | Unbounded knapsack DP |
| `LongestIncreasingSubsequence` | `dynamicprogramming` | O(n²) DP and O(n log n) binary search |
| `EditDistance` | `dynamicprogramming` | 2-D grid DP on two strings |
| `UniquePaths` | `dynamicprogramming` | Recursion -> memoization -> tabulation -> closed form |
| `JumpGame` | `dynamicprogramming` | Greedy reachable-frontier tracking |
| `GasStation` | `dynamicprogramming` | Greedy running-tank reset |

Shared helpers (`ListNode`, `TreeNode`) live in `com.codivora.education.dsainterview.support` and are reused by every linked-list and tree problem instead of being redefined per class.

Run all tests: `mvn test`
