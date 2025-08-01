# Palindrome Check 

## Problem Statement
Check whether a given string is a palindrome, considering only alphanumeric characters and ignoring cases.

Example:  
`s = "A man, a plan, a canal: Panama"` → **true**  
`s = "race a car"` → **false**

---

## Input
- A string `s` containing letters, digits, spaces, and punctuation.

## Output
- Return `true` if `s` is a palindrome after removing non-alphanumeric characters and ignoring case.
- Return `false` otherwise.

---

## Approach (Algorithm)
1. **Clean the string**:
   - Iterate through each character.
   - Keep only alphanumeric characters using `Character.isLetterOrDigit()`.
   - Convert them to lowercase.
2. **Two-pointer palindrome check**:
   - Use two pointers: one starting from the left and one from the right.
   - Compare characters:
     - If any mismatch occurs → return `false`.
     - Otherwise move pointers towards the center.
3. If no mismatches are found, return `true`.

---

## Test Cases
### Test Case 1
**Input:**  
`"A man, a plan, a canal: Panama"`  
**Cleaned String:**  
`"amanaplanacanalpanama"`  
**Expected Output:**  
`true`

### Test Case 2
**Input:**  
`"race a car"`  
**Cleaned String:**  
`"raceacar"`  
**Expected Output:**  
`false`

### Test Case 3
**Input:**  
`" "`  
**Cleaned String:**  
`""`  
**Expected Output:**  
`true`

---

## How to Run
```bash
javac Palindrome_check.java
java Palindrome_check
