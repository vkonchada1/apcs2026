
/**
 * Write a description of class ArrayToolbox here.
 *
 * @author Vinesh Konchada
 * @version 12/4/2026
 */

public class ArrayToolbox
{
    //Helper method to display array contents
    public static void printArray(int[] arr) {
        System.out.print("[");
        for (int i=0; i<arr.length; i++) {
            System.out.print(arr[i]);
            if (i<arr.length-1) {
                System.out.print(", ");
            }
        }
        System.out.print("]");
    }
    
    //Add bonus to every element of grades, capping any score at 100
    public static void curveScores(int[] grades, int bonus) {
        for (int i=0; i<grades.length; i++) {
           grades[i] += bonus;
           if (grades[i] > 100)
               grades[i] = 100;
        }
    }
    
    //This method works on any array sorted or unsorted
    //Worst case - o(n) - Linear Time - inpect all elements
    public static int linearSearch(int[] arr, int target) {
        for (int i=0; i<arr.length; i++) {
            if (arr[i] == target)
                return 1; //immediately exit upon first match
        }
        return -1; //target was not found
    }
    
    //Precondition: arr must be sorted in ascending order
    public static int binarySearch(int[] arr, int target) {
        int low = 0;
        int high = arr.length-1;
        
        while (low<= high) {
            int middle = (low + high) /2;
            
            if (arr[middle] == target)
                return middle;
            else if (target<arr[middle])
                high = middle-1; //Eliminate the upper half
            else 
                low = middle+1; //Eliminate the lower half
        }
        
        return -1;
    }
    
    public static void selectionSort(int[] arr) {
        for ( int i=0; i<arr.length-1; i++) {
            int minIndex = i;
            
            //Find the index of the smallest element in the unsorted region
            for (int j=i+1; j<arr.length;j++) {
                if (arr[j] < arr[minIndex])
                    minIndex = j;
            }
            
            //Swap the found minimum into position i
            int temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }
    
    //Best case: Linear time o(n)
    //Worst case: Quadratic time o(n^2)
    public static void insertionSort(int[] arr) {
        for (int i=0; i<arr.length; i++) {
            int key = arr[i]; //element to insert in to the sorted portion
            int j = i-1;
            
            //Shft elements greater than key to the right
            while (j>=0 && arr[j] > key) {
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
    }
}
