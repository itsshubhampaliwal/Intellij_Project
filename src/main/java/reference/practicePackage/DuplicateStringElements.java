package reference.practicePackage;

import java.util.HashSet;

public class DuplicateStringElements {

    // Program to print the duplicate elements of an array of String

    public static void main(String[] args) {

        //String[] sArray = {"WHITE", "GREEN", "RED", "BLACK", "BLACK", "WHITE"};

        String s = "Great responsibility";
        char[] sArray = s.toCharArray();

        HashSet<Character> color = new HashSet<>();
        HashSet<Character> duplicateColor = new HashSet<>();



        for (char element : sArray) {

            if (color.contains(element)) {
                duplicateColor.add(element);
            } else {
                color.add(element);
            }
        }

        System.out.println("Printing duplicate colors");
        for (char duplicateElement : duplicateColor) {
            System.out.print(duplicateElement);
        }

//        System.out.println("Printing All colors");
//        for (char unique : color) {
//            System.out.print(unique);
//        }

    }


}
