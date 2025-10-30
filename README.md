# LeetCode Top 150 Interview Questions - Java Solutions

This repository contains comprehensive Java solutions for the top 150 LeetCode interview questions asked in product-based companies and startups.

## Table of Contents

### 01. Arrays (Problems 1-20)
- [01. Two Sum](#01-two-sum)
- [02. Best Time to Buy and Sell Stock](#02-best-time-to-buy-and-sell-stock)
- [03. Product of Array Except Self](#03-product-of-array-except-self)
- [04. Maximum Subarray](#04-maximum-subarray)
- [05. Maximum Product Subarray](#05-maximum-product-subarray)
- [06. Search in Rotated Sorted Array](#06-search-in-rotated-sorted-array)
- [07. 3 Sum](#07-3-sum)
- [08. Trapping Rain Water](#08-trapping-rain-water)
- [09. Merge Intervals](#09-merge-intervals)
- [10. Container With Most Water](#10-container-with-most-water)
- [11. Rotate Array](#11-rotate-array)
- [12. Sort Colors (Dutch National Flag)](#12-sort-colors-dutch-national-flag)
- [13. Equilibrium Index](#13-equilibrium-index)
- [14. Kth Largest Element in an Array](#14-kth-largest-element-in-an-array)
- [15. Count Inversions](#15-count-inversions)
- [16. Maximum Sum Circular Subarray](#16-maximum-sum-circular-subarray)
- [17. Merge Sorted Arrays without Extra Space](#17-merge-sorted-arrays-without-extra-space)
- [18. Find Duplicates in Array](#18-find-duplicates-in-array)
- [19. Wave Array](#19-wave-array)
- [20. Alternate High Low Array](#20-alternate-high-low-array)

### 02. Strings (Problems 21-40)
- [21. Longest Substring Without Repeating Characters](#21-longest-substring-without-repeating-characters)
- [22. Group Anagrams](#22-group-anagrams)
- [23. Longest Palindromic Substring](#23-longest-palindromic-substring)
- [24. Smallest Window Containing All Characters](#24-smallest-window-containing-all-characters)
- [25. Check for Anagram](#25-check-for-anagram)
- [26. Longest Common Prefix](#26-longest-common-prefix)
- [27. String to Integer (Atoi)](#27-string-to-integer-atoi)
- [28. Valid Palindrome](#28-valid-palindrome)
- [29. Implement strStr()](#29-implement-strstr)
- [30. Multiply Strings](#30-multiply-strings)
- [31. Remove Duplicate Characters](#31-remove-duplicate-characters)
- [32. Check Balanced Parentheses](#32-check-balanced-parentheses)
- [33. Reverse Words in a Sentence](#33-reverse-words-in-a-sentence)
- [34. Count and Say](#34-count-and-say)
- [35. Run-Length Encoding](#35-run-length-encoding)
- [36. Compare Version Numbers](#36-compare-version-numbers)
- [37. Longest Prefix Suffix (KMP)](#37-longest-prefix-suffix-kmp)
- [38. String Compression](#38-string-compression)
- [39. Check if Rotations](#39-check-if-rotations)
- [40. Check if Strings are Isomorphic](#40-check-if-strings-are-isomorphic)

### 03. Matrix (Problems 41-60)
- [41. Set Matrix Zeroes](#41-set-matrix-zeroes)
- [42. Spiral Matrix](#42-spiral-matrix)
- [43. Search a 2D Matrix](#43-search-a-2d-matrix)
- [44. Word Search](#44-word-search)
- [45. Rotate Image (Matrix)](#45-rotate-image-matrix)
- [46. Number of Islands](#46-number-of-islands)
- [47. Max Area of Island](#47-max-area-of-island)
- [48. Flood Fill](#48-flood-fill)
- [49. Matrix Block Sum](#49-matrix-block-sum)
- [50. Diagonal Traverse](#50-diagonal-traverse)
- [51. Transpose of a Matrix](#51-transpose-of-a-matrix)
- [52. Boolean Matrix Problem](#52-boolean-matrix-problem)
- [53. Find Row with Max 1s](#53-find-row-with-max-1s)
- [54. Search Element in Sorted Matrix](#54-search-element-in-sorted-matrix)
- [55. Count Total Set Bits in Matrix](#55-count-total-set-bits-in-matrix)
- [56. Rotate Matrix by 90 Degree](#56-rotate-matrix-by-90-degree)
- [57. Find Median in Row-wise Sorted Matrix](#57-find-median-in-row-wise-sorted-matrix)
- [58. Count Squares in Binary Matrix](#58-count-squares-in-binary-matrix)
- [59. Kth Smallest Element in Sorted Matrix](#59-kth-smallest-element-in-sorted-matrix)
- [60. Matrix Diagonal Sum](#60-matrix-diagonal-sum)

### 04. Stack & Queue (Problems 61-70)
- [61. Next Greater Element](#61-next-greater-element)
- [62. Valid Parentheses](#62-valid-parentheses)
- [63. Evaluate Reverse Polish Notation](#63-evaluate-reverse-polish-notation)
- [64. Implement Queue using Stacks](#64-implement-queue-using-stacks)
- [65. The Celebrity Problem](#65-the-celebrity-problem)
- [66. Stock Span Problem](#66-stock-span-problem)
- [67. Sliding Window Maximum](#67-sliding-window-maximum)
- [68. Implement Stack using Queues](#68-implement-stack-using-queues)
- [69. First Non-Repeating Character in Stream](#69-first-non-repeating-character-in-stream)
- [70. LRU Cache (Design)](#70-lru-cache-design)

### 05. Tree (Problems 71-90)
- [71. Maximum Depth of Binary Tree](#71-maximum-depth-of-binary-tree)
- [72. Validate Binary Search Tree](#72-validate-binary-search-tree)
- [73. Lowest Common Ancestor of BST](#73-lowest-common-ancestor-of-bst)
- [74. Binary Tree Level Order Traversal](#74-binary-tree-level-order-traversal)
- [75. Invert/Flip Binary Tree](#75-invertflip-binary-tree)
- [76. Serialize and Deserialize Binary Tree](#76-serialize-and-deserialize-binary-tree)
- [77. Construct Binary Tree from Preorder and Inorder](#77-construct-binary-tree-from-preorder-and-inorder)
- [78. Path Sum](#78-path-sum)
- [79. Symmetric Tree](#79-symmetric-tree)
- [80. Subtree of Another Tree](#80-subtree-of-another-tree)
- [81. Print Boundary of Binary Tree](#81-print-boundary-of-binary-tree)
- [82. Right View of Binary Tree](#82-right-view-of-binary-tree)
- [83. Left View of Binary Tree](#83-left-view-of-binary-tree)
- [84. Convert Binary Tree to DLL](#84-convert-binary-tree-to-dll)
- [85. K Distance from Root](#85-k-distance-from-root)
- [86. Zigzag Level Order Traversal](#86-zigzag-level-order-traversal)
- [87. Print All Root to Leaf Paths](#87-print-all-root-to-leaf-paths)
- [88. Flatten Binary Tree to Linked List](#88-flatten-binary-tree-to-linked-list)
- [89. Diagonal Traversal of Binary Tree](#89-diagonal-traversal-of-binary-tree)
- [90. Bottom View of Binary Tree](#90-bottom-view-of-binary-tree)

### 06. Heap (Problems 91-95)
- [91. Top K Frequent Elements](#91-top-k-frequent-elements)
- [92. Find Median from Data Stream](#92-find-median-from-data-stream)
- [93. Kth Largest Element in an Array](#93-kth-largest-element-in-an-array)
- [94. Merge k Sorted Lists](#94-merge-k-sorted-lists)
- [95. Rearrange Characters by Frequency](#95-rearrange-characters-by-frequency)

### 07. Graph (Problems 96-115)
- [96. Number of Islands](#96-number-of-islands)
- [97. Clone Graph](#97-clone-graph)
- [98. Course Schedule](#98-course-schedule)
- [99. Pacific Atlantic Water Flow](#99-pacific-atlantic-water-flow)
- [100. Detect Cycle in Directed Graph](#100-detect-cycle-in-directed-graph)
- [101. Check Bipartite Graph](#101-check-bipartite-graph)
- [102. Topological Sorting](#102-topological-sorting)
- [103. Flood Fill Algorithm](#103-flood-fill-algorithm)
- [104. Snake and Ladder Problem](#104-snake-and-ladder-problem)
- [105. Dijkstra's Algorithm](#105-dijkstras-algorithm)
- [106. Bellman-Ford Algorithm](#106-bellman-ford-algorithm)
- [107. Detect Cycle in Undirected Graph](#107-detect-cycle-in-undirected-graph)
- [108. Union-Find Cycle Detection](#108-union-find-cycle-detection)
- [109. Minimum Spanning Tree (Prim's)](#109-minimum-spanning-tree-prims)
- [110. Kruskal's Algorithm](#110-kruskals-algorithm)
- [111. Detect Cycle in a Graph using DFS](#111-detect-cycle-in-a-graph-using-dfs)

### 08. Bit Manipulation (Problems 112-118)
- [112. Single Number](#112-single-number)
- [113. Power of Two](#113-power-of-two)
- [114. Sum of Two Integers (No + or -)](#114-sum-of-two-integers-no--or--)
- [115. Number of Steps to Reduce a Number to Zero](#115-number-of-steps-to-reduce-a-number-to-zero)
- [116. Check if a Number is Sparse](#116-check-if-a-number-is-sparse)
- [117. Swap All Odd and Even Bits](#117-swap-all-odd-and-even-bits)
- [118. Check if Power of 4](#118-check-if-power-of-4)

### 09. Dynamic Programming (Problems 119-134)
- [119. 0/1 Knapsack Problem](#119-01-knapsack-problem)
- [120. Longest Increasing Subsequence](#120-longest-increasing-subsequence)
- [121. Longest Common Subsequence](#121-longest-common-subsequence)
- [122. Word Break](#122-word-break)
- [123. Coin Change](#123-coin-change)
- [124. Decode Ways](#124-decode-ways)
- [125. Unique Paths with Obstacles](#125-unique-paths-with-obstacles)
- [126. Rod Cutting](#126-rod-cutting)
- [127. Subset Sum Problem](#127-subset-sum-problem)
- [128. Combination Sum](#128-combination-sum)
- [129. Jump Game](#129-jump-game)
- [130. Count Number of Ways to Cover Distance](#130-count-number-of-ways-to-cover-distance)
- [131. Climbing Stairs (Nth Stair Problem)](#131-climbing-stairs-nth-stair-problem)
- [132. House Robber (Max Stolen Value)](#132-house-robber-max-stolen-value)
- [133. Minimum Cost Climbing Stairs](#133-minimum-cost-climbing-stairs)
- [134. Minimum Path Sum](#134-minimum-path-sum)

### 10. Greedy (Problems 135-150)
- [135. Activity Selection Problem](#135-activity-selection-problem)
- [136. Job Sequencing Problem](#136-job-sequencing-problem)
- [137. Fractional Knapsack](#137-fractional-knapsack)
- [138. Minimum Number of Platforms](#138-minimum-number-of-platforms)
- [139. Huffman Coding](#139-huffman-coding)
- [140. Dijkstra's Algorithm (Greedy + Graph)](#140-dijkstras-algorithm-greedy--graph)
- [141. Minimum Cost of Ropes](#141-minimum-cost-of-ropes)
- [142. Candy](#142-candy)
- [143. Gas Station](#143-gas-station)
- [144. Coin Change (Min Number of Coins)](#144-coin-change-min-number-of-coins)
- [145. Jump Game II](#145-jump-game-ii)
- [146. Lemonade Change](#146-lemonade-change)
- [147. Assign Cookies](#147-assign-cookies)
- [148. Maximum Units on a Truck](#148-maximum-units-on-a-truck)
- [149. Minimum Add to Make Parentheses Valid](#149-minimum-add-to-make-parentheses-valid)
- [150. Partition Labels](#150-partition-labels)

## Solution Structure

Each solution includes:
- **Problem Description**: Clear explanation of the problem
- **Approach**: Step-by-step algorithm explanation
- **Time Complexity**: Big O notation analysis
- **Space Complexity**: Space usage analysis
- **Java Implementation**: Complete, well-commented code
- **Test Cases**: Example inputs and expected outputs

## How to Use

1. Navigate to the specific problem folder
2. Read the problem description and approach
3. Study the Java implementation
4. Run the code with provided test cases
5. Practice variations and edge cases

## Contributing

Feel free to contribute improvements, additional test cases, or alternative solutions!

## License

This project is for educational purposes. Use it to prepare for coding interviews and improve your problem-solving skills.

