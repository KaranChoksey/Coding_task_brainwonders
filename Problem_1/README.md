# Binary Search

## Problem Statement
Implement a binary search algorithm on a sorted integer array to find the index of a given target value.

- If the target exists, return its index.
- If the target does not exist, return `-1`.

---

## Input
- `arr`: A sorted integer array.
- `target`: Integer value to search in the array.

## Output
- Index of the target value if found.
- `-1` if the target value does not exist.

---

## Approach (Algorithm)
1. Initialize two pointers:
   - `low = 0`
   - `high = arr.length - 1`
2. Repeat while `low <= high`:
   - Find `mid = (low + high) / 2`.
   - If `arr[mid] == target`, return `mid`.
   - If `arr[mid] < target`, search in the right half (`low = mid + 1`).
   - Else, search in the left half (`high = mid - 1`).
3. If the loop ends, return `-1` (target not found).

---

## Test Cases
### Test Case 1
**Input:**  
`arr = [-1,0,3,5,9,12]`, `target = 9`  
**Expected Output:**  
`4`

### Test Case 2
**Input:**  
`arr = [-1,0,3,5,9,12]`, `target = 10`  
**Expected Output:**  
`-1`

### Test Case 3
**Input:**  
`arr = [2]`, `target = 2`  
**Expected Output:**  
`0`

---

## How to Run
```bash
javac Binary_search.java
java Binary_search
