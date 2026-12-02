// Main class that holds our Selection Sort program (must match the file name Selection.java).
public class Selection {

    // Helper method to display every element of the array on the screen.
    public static void printArr(int arr[]) {
        // Loop through every index from 0 up to the last index (arr.length - 1).
        for (int i = 0; i < arr.length; i++) {
            // Print the current number followed by a space (stays on the same line).
            System.out.print(arr[i] + " ");
        }
        // Move the cursor to a new line after printing all numbers.
        System.out.println();
    }

    // Core idea of Selection Sort:
    // In every round, FIND the smallest number in the unsorted part and SWAP it to the front.
    public static void selectionSort(int arr[]) {
        // Outer loop: picks the current position 'i' that we want to fill with the next smallest number.
        // Runs up to arr.length - 1 because once the first (n-1) numbers are sorted, the last one is automatically in place.
        for (int i = 0; i < arr.length - 1; i++) {
            // Assume the number at the current position 'i' is the smallest for now (store its INDEX, not its value).
            int min = i;
            // Inner loop: scan the rest of the unsorted array (from i + 1 to the end) to see if a smaller number exists.
            for (int j = i + 1; j < arr.length; j++) {
                // Compare our current smallest number arr[min] with the next number arr[j].
                if (arr[min] > arr[j]) {
                    // We found a smaller number! Update 'min' to remember its index 'j'.
                    min = j;
                }
            }

            // Now 'min' holds the index of the smallest number in the unsorted part.
            // Swap arr[min] (smallest number) with arr[i] (front of the unsorted part) using a temporary variable:
            // Step 1: Save the smallest number in 'temp' so we don't lose it.
            int temp = arr[min];
            // Step 2: Move the number currently at position 'i' into the 'min' spot.
            arr[min] = arr[i];
            // Step 3: Put the smallest number (from 'temp') into its final sorted position 'i'.
            arr[i] = temp;
        }
    }

    // Starting point of the program — Java always begins execution here.
    public static void main(String args[]) {
        // Create the unsorted array we want to sort in ascending (smallest to biggest) order.
        int arr[] = {5, 4, 1, 3, 2};
        // Call selectionSort to arrange the array in place (modifies 'arr' directly).
        selectionSort(arr);
        // Call printArr to print the sorted array: 1 2 3 4 5.
        printArr(arr);
    }
}
