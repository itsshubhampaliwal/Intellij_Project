package reference.practicePackage;

public class ReverseArrayPrint {

    //Program to print array in Reverse order in java

    public static void main(String[] args) {

        String[] number = new String[]{"One", "Two", "Three", "Four"};

        System.out.println("Printing array using for loop");
        for (int i = number.length - 1; i >= 0; i--) {

            System.out.println(number[i]);
        }


        System.out.println("\n Printing array using while loop");
        int index = number.length - 1;
        while (index >= 0) {
            System.out.println(number[index]);
            index--;
        }


    }


}

