package reference.practicePackage;

public class DuplicateNumberElements {

    // Program to print the duplicate elements of an array of int

    public static void main(String[] args) {

        int[] iArray = {8, 12, 13, 11, 8, 12, 14, 15};

        for (int i = 0; i < iArray.length; i++) {

            for (int j = i+1; j < iArray.length; j++) {

                if (iArray[i] == iArray[j]) {
                    System.out.print(iArray[j] + " ");
                }

            }
        }


    }
}
