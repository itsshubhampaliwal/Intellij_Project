package reference.practicePackage;

public class CopyElementsOfArray {

    // 1) Program to copy all elements of one array into another array

    public static void main(String[] args) {

        int[] array1 = new  int[]{20,10,40,20};

        int[] array2 = new  int[array1.length];

        for (int i=0;i<array1.length;i++){

            array2=array1;
        }

        System.out.println("Elements of original array: ");
        for (int i=0;i<array1.length;i++){

            System.out.println(array1[i]);
        }

        System.out.println("\n Elements of copied array: ");
        for (int i =0;i<array2.length;i++){
            System.out.println(array2[i]);
        }

    }


}
