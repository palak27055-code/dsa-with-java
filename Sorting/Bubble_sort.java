package Sorting;
import java.util.*;

public class Bubble_sort {

    public static void main(String[] args) {
        int[] arr = {5, 4, 3, 2, 1};
        bubble(arr);
            System.out.print(Arrays.toString(arr));
        
    }

    static void bubble(int[] arr){
        boolean swapped;
        //run the steps n-1 times
        for(int i=0; i<arr.length; i++){
            swapped = false;
            //for each step, max item will come at the last index
            for(int j=1; j<arr.length-i; j++){
                //swap if the item is smaller than the previous item
                if(arr[j]<arr[j-1]){
                    //swap
                    int temp = arr[j];
                    arr[j] = arr[j-1];
                    arr[j-1] = temp;
                    swapped = true;
                }
            }
            // If no two elements were swapped by inner loop, then the array is sorted
            if(!swapped){
                break;
            }
        }
    }
}