# Selection Sort in Java

## What is Selection Sort?

Selection Sort is a simple sorting algorithm that arranges elements
in ascending or descending order.

The basic idea is to find the smallest element from the unsorted
part of the array and place it at its correct position.

We repeat this process until the entire array is sorted.

## Problem Statement

Given an unsorted array of integers, sort the array in ascending
order using the Selection Sort algorithm.

### Input

```java
arr[] = {5, 4, 1, 3, 2}
```

### Output

```java
1 2 3 4 5
```

## How to Think Before Solving the Problem?

Before writing the code, think about the following questions:

1. Which element should be at the first position in a sorted array?
   - The smallest element.

2. How can we find the smallest element?
   - Traverse the unsorted part of the array and compare its elements.

3. What should we do after finding the smallest element?
   - Swap it with the first element of the unsorted part.

4. What should we do next?
   - Move to the next position and repeat the same process.

5. When should we stop?
   - When all elements are placed at their correct positions.

This is the fundamental logic behind Selection Sort.

## Logic Behind the Code

### Step 1: Create the Outer Loop

```java
for(int i = 0; i < arr.length - 1; i++)
```

The outer loop determines the position where we want to place
the smallest element.

We perform n-1 rounds because once the first n-1 elements are
sorted, the last element is automatically at its correct position.

### Step 2: Assume the Current Element is the Smallest

```java
int min = i;
```

Initially, we assume that the element at index i is the smallest
element in the unsorted part of the array.

Remember that min stores the INDEX of the smallest element,
not its actual value.

### Step 3: Search for the Smallest Element

```java
for(int j = i + 1; j < arr.length; j++)
```

The inner loop searches through the remaining unsorted elements
to find the actual smallest element.

We start from i+1 because the element at index i is already
considered our initial minimum.

### Step 4: Update the Minimum Index

```java
if(arr[min] > arr[j]){
    min = j;
}
```

We compare the current smallest element with every remaining
element.

If we find a smaller element, we update min with its index.

By the end of the inner loop, min contains the index of the
smallest element in the unsorted part of the array.

### Step 5: Swap the Elements

```java
int temp = arr[min];
arr[min] = arr[i];
arr[i] = temp;
```

After finding the smallest element, we swap it with the element
at index i.

This places the smallest element at its correct position.

Unlike Bubble Sort, Selection Sort performs the swap after
completing the inner loop.

### Step 6: Repeat the Process

The outer loop moves to the next position, and the same process
is repeated for the remaining unsorted elements.

Eventually, the entire array becomes sorted.

## Dry Run

Original Array:

[5, 4, 1, 3, 2]

### Round 1 (i = 0)

- Assume 5 is the smallest element.
- Search the remaining elements.
- Find 1 as the smallest element at index 2.
- Swap 5 with 1.

Array: [1, 4, 5, 3, 2]

Sorted Part:   [1]
Unsorted Part: [4, 5, 3, 2]

### Round 2 (i = 1)

- Assume 4 is the smallest element.
- Search the remaining unsorted elements.
- Find 2 as the smallest element at index 4.
- Swap 4 with 2.

Array: [1, 2, 5, 3, 4]

Sorted Part:   [1, 2]
Unsorted Part: [5, 3, 4]

### Round 3 (i = 2)

- Assume 5 is the smallest element.
- Find 3 as the smallest element at index 3.
- Swap 5 with 3.

Array: [1, 2, 3, 5, 4]

Sorted Part:   [1, 2, 3]
Unsorted Part: [5, 4]

### Round 4 (i = 3)

- Assume 5 is the smallest element.
- Find 4 as the smallest element at index 4.
- Swap 5 with 4.

Array: [1, 2, 3, 4, 5]

The array is now completely sorted.

## Visual Representation

| Round    | Array           | Smallest Selected |
|----------|-----------------|-------------------|
| Original | [5, 4, 1, 3, 2] | -                 |
| Round 1  | [1, 4, 5, 3, 2] | 1                 |
| Round 2  | [1, 2, 5, 3, 4] | 2                 |
| Round 3  | [1, 2, 3, 5, 4] | 3                 |
| Round 4  | [1, 2, 3, 4, 5] | 4                 |

## Flow of Execution

1. The execution starts from the main() method.
2. An unsorted integer array is created.
3. The selectionSort() method is called.
4. The outer loop selects the current position.
5. The inner loop finds the smallest remaining element.
6. The smallest element is swapped into its correct position.
7. The process repeats until the array is sorted.
8. The printArr() method prints the sorted array.

## Time and Space Complexity

| Case         | Complexity |
|--------------|------------|
| Best Case    | O(n²)      |
| Average Case | O(n²)      |
| Worst Case   | O(n²)      |
| Space        | O(1)       |

### Why is Time Complexity O(n²)?

Selection Sort uses two nested loops to find the smallest
element in each round.

For an array of 5 elements:

Total comparisons = 4 + 3 + 2 + 1 = 10

Even if the array is already sorted, Selection Sort still
searches the remaining elements in every round.

Therefore, its time complexity remains O(n²).

### Why is Space Complexity O(1)?

We are sorting the original array without creating another array.

Only a few variables such as i, j, min and temp are used.

Therefore, the extra space required is constant.

## Selection Sort vs Bubble Sort

| Selection Sort | Bubble Sort |
|----------------|-------------|
| Selects the smallest element | Compares adjacent elements |
| Places elements from the beginning | Moves largest elements towards the end |
| Swaps after the inner loop | Swaps during the inner loop |
| Generally performs fewer swaps | Can perform many swaps |
| O(n²) average time complexity | O(n²) average time complexity |

## Key Learnings

- Understanding nested loops.
- Finding the minimum element in an array.
- Understanding the difference between an index and a value.
- Swapping elements using a temporary variable.
- Understanding sorted and unsorted portions of an array.
- Understanding time and space complexity.
- Developing problem-solving and logical thinking skills.

## Important Point to Remember

Selection Sort = Select the smallest element + Swap it into
the correct position + Repeat.

---

Part of my Data Structures and Algorithms learning journey
using Java.