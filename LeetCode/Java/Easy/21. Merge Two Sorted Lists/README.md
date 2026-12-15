# 📝 21. Merge Two Sorted Lists (LeetCode)

🔗 [Problem Link](https://leetcode.com/problems/merge-two-sorted-lists/)

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-brightgreen) ![Language](https://img.shields.io/badge/Language-Java-blue)

### 💡 Tags
Linked List, Recursion

### 🚀 Performance
- **Runtime:** 0 ms
- **Memory:** 44.6 MB

---

### 📜 Problem Description

You are given the heads of two sorted linked lists  `list1`  and  `list2` .

Merge the two lists into one  **sorted**  list. The merged list must contain all the original nodes, with their links rearranged so that the values are in non-decreasing order.

Return  *the head of the merged linked list* .

**Example 1:**

 ![image](https://assets.leetcode.com/uploads/2020/10/03/merge_ex1.jpg) 

```
Input: list1 = [1,2,4], list2 = [1,3,4]
Output: [1,1,2,3,4,4]

```

**Example 2:**

```
Input: list1 = [], list2 = []
Output: []

```

**Example 3:**

```
Input: list1 = [], list2 = [0]
Output: [0]

```

**Constraints:**

	
- The number of nodes in both lists is in the range  `[0, 50]` .
	
- `-100 <= Node.val <= 100`
	
- Both  `list1`  and  `list2`  are sorted in  **non-decreasing**  order.