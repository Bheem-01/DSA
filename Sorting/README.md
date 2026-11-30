# Bubble Sort in Java

## 1. Problem Statement

Given an unsorted array of integers, sort the array in ascending order using the Bubble Sort algorithm.

### Example

**Input:** `[5, 4, 1, 3, 2]`

**Output:** `[1, 2, 3, 4, 5]`

## 2. What is Bubble Sort?

Bubble Sort is a simple sorting algorithm that repeatedly compares two adjacent elements and swaps them if they are in the wrong order.

After every round, the largest element of the remaining unsorted portion reaches its correct position at the end of the array.

It is called Bubble Sort because larger elements gradually bubble up towards the end of the array.

## 3. How to Think Before Solving the Problem

Before writing the code, we need to break the problem into smaller logical steps.

### Step 1: Understand the requirement

We need to arrange the elements from smallest to largest. Therefore, a smaller element should always appear before a larger element.

### Step 2: Compare adjacent elements

Instead of comparing all elements at once, we can compare two neighbouring elements.

If the left element is greater than the right element, we need to swap them.

Condition: `arr[j] > arr[j+1]`

### Step 3: Traverse the entire array

Comparing only the first two elements will not sort the entire array. Therefore, we need a loop to compare every adjacent pair.

This becomes our inner loop.

### Step 4: Repeat the process

After completing one round, only the largest element is guaranteed to reach its correct position.

We need to repeat the process until the entire array becomes sorted.

This creates the need for an outer loop.

### Step 5: Avoid unnecessary comparisons

After every round, one more element reaches its correct position at the end.

There is no need to compare those elements again. Therefore, we reduce the number of comparisons after every round.

This is why we use `arr.length - 1 - turn` in the inner loop.

## 4. Algorithm

1. Start from the first element of the array.
2. Compare the current element with its next adjacent element.
3. Swap them if the current element is greater than the next element.
4. Move to the next pair and repeat the comparison.
5. After completing one round, the largest unsorted element reaches its correct position.
6. Repeat the process for `n-1` rounds.
7. Print the sorted array.

## 5. Dry Run

**Original Array:** `[5, 4, 1, 3, 2]`

### Round 1 (turn = 0)

| Comparison | Action | Array |
|---|---|---|
| 5 and 4 | Swap | [4, 5, 1, 3, 2] |
| 5 and 1 | Swap | [4, 1, 5, 3, 2] |
| 5 and 3 | Swap | [4, 1, 3, 5, 2] |
| 5 and 2 | Swap | [4, 1, 3, 2, 5] |

Element 5 reaches its correct position.

### Round 2 (turn = 1)

| Comparison | Action | Array |
|---|---|---|
| 4 and 1 | Swap | [1, 4, 3, 2, 5] |
| 4 and 3 | Swap | [1, 3, 4, 2, 5] |
| 4 and 2 | Swap | [1, 3, 2, 4, 5] |

Element 4 reaches its correct position.

### Round 3 (turn = 2)

| Comparison | Action | Array |
|---|---|---|
| 1 and 3 | No swap | [1, 3, 2, 4, 5] |
| 3 and 2 | Swap | [1, 2, 3, 4, 5] |

Element 3 reaches its correct position.

### Round 4 (turn = 3)

| Comparison | Action | Array |
|---|---|---|
| 1 and 2 | No swap | [1, 2, 3, 4, 5] |

The entire array is now sorted.

## 6. Java Implementation

```java
public class BubbleSort {

    public static void bubbleSort(int arr[]) {

        for(int turn = 0; turn < arr.length - 1; turn++) {

            for(int j = 0; j < arr.length - 1 - turn; j++) {

                if(arr[j] > arr[j+1]) {

                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    public static void printArr(int arr[]) {

        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }

        System.out.println();
    }

    public static void main(String args[]) {

        int arr[] = {5, 4, 1, 3, 2};

        bubbleSort(arr);
        printArr(arr);
    }
}
```

## 7. Understanding the Code Logic

### Outer Loop

```java
for(int turn = 0; turn < arr.length - 1; turn++)
```

The outer loop controls the number of sorting rounds. For an array containing `n` elements, a maximum of `n-1` rounds is sufficient to sort the entire array.

### Inner Loop

```java
for(int j = 0; j < arr.length - 1 - turn; j++)
```

The inner loop compares adjacent elements and moves the largest unsorted element towards the end.

We subtract `1` to prevent accessing an invalid array index through `arr[j+1]`.

We subtract `turn` because elements at the end are already sorted after each completed round.

### Comparison Condition

```java
if(arr[j] > arr[j+1])
```

This condition checks whether two adjacent elements are in the wrong order.

If the left element is greater than the right element, swapping is required.

### Swapping Logic

```java
int temp = arr[j];
arr[j] = arr[j+1];
arr[j+1] = temp;
```

A temporary variable is used to store the original value of the left element so that it is not lost during swapping.

For example, if the elements are 5 and 4:

- Store 5 in `temp`.
- Replace 5 with 4.
- Place the value stored in `temp` at the second position.

The result becomes 4 and 5.

## 8. Program Execution Flow

```text
Start
  |
  v
Initialize the array
  |
  v
Call bubbleSort()
  |
  v
Start outer loop
  |
  v
Start inner loop
  |
  v
Compare adjacent elements
  |
  v
Is left element greater than right?
  |
  +-- Yes --> Swap elements
  |
  +-- No ---> Continue
  |
  v
Repeat remaining comparisons
  |
  v
Complete all sorting rounds
  |
  v
Call printArr()
  |
  v
Print sorted array
  |
  v
End
```

## 9. Output

```text
1 2 3 4 5
```

## 10. Time and Space Complexity

| Case | Complexity |
|---|---|
| Best Case | O(n²) |
| Average Case | O(n²) |
| Worst Case | O(n²) |
| Auxiliary Space | O(1) |

The time complexity is O(n²) because we use two nested loops to perform repeated comparisons.

The auxiliary space complexity is O(1) because we sort the original array without creating another array. Only a few additional variables are required.

**Note:** This implementation performs all sorting rounds even if the array becomes sorted early. An optimized Bubble Sort using a boolean swap flag can achieve O(n) time complexity in the best case.

## 11. Advantages

- Easy to understand and implement.
- Helps beginners understand sorting fundamentals.
- Does not require additional array storage.
- It is a stable sorting algorithm.
- It sorts elements in place.

## 12. Limitations

- Inefficient for large datasets.
- Requires many comparisons and swaps.
- Slower than efficient algorithms such as Merge Sort and Heap Sort for large arrays.

## 13. Key Concepts Learned

- Array traversal
- Nested loops
- Adjacent element comparison
- Swapping using a temporary variable
- Array index management
- In-place sorting
- Time and space complexity
- Algorithm optimization
- Logical problem-solving

## 14. DSA Problem-Solving Takeaway

Whenever I encounter a sorting problem, I should ask myself:

- What is the expected order of elements?
- Which elements should I compare?
- Under what condition should I swap them?
- How many times should I repeat the process?
- Which elements are already in their correct positions?
- How can I reduce unnecessary operations?

The objective is not just to memorize the Bubble Sort algorithm but to understand how a complex problem can be broken down into smaller, manageable logical steps.

---

**Language:** Java

**Topic:** Sorting Algorithms

**Algorithm:** Bubble Sort

**Difficulty:** Beginner

*Part of my Data Structures and Algorithms learning journey in Java — focusing on building problem-solving skills, understanding algorithms, and improving logical thinking.*