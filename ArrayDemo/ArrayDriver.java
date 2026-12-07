
/**
 * Write a description of class ArrayDriver here.
 *
 * @author Vinesh Konchada
 * @version 12/4/2026
 */

public class ArrayDriver
{
    public static void main(String[] args) {
        //Create an array with an intializer list
        int[] scores = {88, 72, 95, 64, 91, 77, 83};
        
        //Create an array with defalut values
        int[] emptySlots = new int[5];
        
        ArrayToolbox.curveScores(scores, 10);
        //ArrayToolbox.selectionSort(scores);
        ArrayToolbox.insertionSort(scores);
        ArrayToolbox.printArray(scores);
        System.out.println();
        ArrayToolbox.printArray(emptySlots);
        
        //ArrayIndexOutOfBoundsExcetion
        //System.out.println(scores[scores.length]);
    }
}
