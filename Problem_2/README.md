# Two Sum 

## Problem Statement
Given an array of integers, return the indices of the two numbers such that they add up to a specific target.  
If no pair exists, print `No valid pair found`.

---

## Input
- `nums`: An integer array.
- `target`: The target sum.

## Output
- Indices `[i, j]` of the two numbers such that `nums[i] + nums[j] = target`.
- If no such pair exists, output `No valid pair found`.

---

## Approach (Algorithm)
1. Use a **nested loop**:
   - For each element `nums[i]`, check every other element `nums[j] (j > i)`.
   - If `nums[i] + nums[j] == target`, return indices `[i, j]`.
2. If no pair is found after checking all pairs, return an empty array.
3. While printing:
   - If the returned array has 2 elements → print indices.
   - Else → print `"No valid pair found"`.

---

## Test Cases
### Test Case 1
**Input:**  
`nums = [2, 7, 11, 15]`, `target = 9`  
**Expected Output:**  
`[0, 1]`

### Test Case 2
**Input:**  
`nums = [2, 7, 11, 15]`, `target = 6`  
**Expected Output:**  
`No valid pair found`

### Test Case 3
**Input:**  
`nums = [3, 3]`, `target = 6`  
**Expected Output:**  
`[0, 1]`

---

## How to Run
```bash
javac Two_Sum.java
java Two_Sum
