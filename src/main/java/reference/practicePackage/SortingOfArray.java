package reference.practicePackage;

import java.util.*;

public class SortingOfArray {

    public static void main(String[] args) {


//        int[] iArray = {8,5,9,10,3,12,11,16,4};
//
//        Arrays.sort(iArray);
//
//        System.out.println("Sorting of array in ascending order: ");
//        for (int element:iArray) {
//            System.out.print(element+" ");
//        }
//
//        //Arrays.sort(iArray);
//
//        System.out.println("\nSorting of array in descending order: ");
//        int startIndex = 0;
//        int endIndex = iArray.length -1;
//        while (startIndex<endIndex){
//            int tempIndex = iArray[startIndex];
//            iArray[startIndex]=iArray[endIndex];
//            iArray[endIndex]=tempIndex;
//            startIndex++;
//            endIndex--;
//        }
//
//        for (int element:iArray) {
//            System.out.print(element+" ");
//        }

        Integer[] iArray = {8,5,9,10,3,12,11,16,4};

        // Convert the array to a List
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(iArray));

        // Sort the list in ascending order
        Collections.sort(list);

        // Print the sorted list
        System.out.println("Sorted list in ascending order: ");
        for (Integer element:list) {
            System.out.print(element+" ");
        }

        // Sort the list in descending order
        Collections.sort(list, Collections.reverseOrder());

        // Print the sorted list in descending order
        System.out.println("\nSorted list in descending order: ");
        for (Integer element : list) {
            System.out.print(element+" ");
        }

    }


}
