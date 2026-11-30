// This is our main box (class) where we keep all our sorting instructions.
public class BubbleSort{
    // This is a helper recipe called "bubbleSort" that takes a list of numbers (arr) to put in order.
    public static void bubbleSort (int arr[]){
        // Outer loop: Count how many rounds of sorting we need to do (if there are 5 numbers, we do 4 rounds).
        for(int turn = 0; turn<arr.length-1; turn++){
            // Inner loop: Walk through the list and look at pairs of numbers standing next to each other.
            // We subtract "turn" because the biggest numbers are already standing in their final spots at the end!
            for(int j=0; j<arr.length-1-turn; j++){
                // Check if the number on the left (arr[j]) is bigger than the number right next to it on the right (arr[j+1]).
                if(arr[j]> arr[j+1]){
                    // Step 1 of swapping: Put the left number into an empty spare box (temp) so we don't lose it.
                    int temp = arr[j];
                    // Step 2 of swapping: Move the smaller right number into the left spot.
                    arr[j] = arr[j+1];
                    // Step 3 of swapping: Take the bigger number out of our spare box (temp) and put it into the right spot.
                    arr[j+1] = temp;
                }
            }
        }
    }
    // This is another helper recipe called "printArr" that shows our list of numbers on the screen.
    public static void printArr(int arr[]){
        // Go through every spot in our list from the first number (0) to the very last number.
        for(int i=0; i<arr.length; i++){
            // Print the number at the current spot, followed by a space so the numbers don't stick together.
            System.out.print(arr[i] + " ");

        }
        // Jump to a new empty line on the screen after all numbers are printed.
        System.out.println();
    }
    // This is the starting button of our program — Java always begins reading from "main".
    public static void main(String args[]){
        // Create our messy list of numbers that we want to sort from smallest to biggest.
        int arr[] = {5,4,1,3,2};
        // Call our "bubbleSort" recipe and hand it our messy list so it can put the numbers in order.
        bubbleSort(arr);
        // Call our "printArr" recipe to show the newly sorted list (1 2 3 4 5) on the screen.
        printArr(arr);
    }
}