package reference.practicePackage;

public class ReverseStringPrint {

    // Program to print reverse string

    public static void main(String[] args) {

        String s = "SHUBHAM PALIWAL";

        char[] charString = s.toCharArray();

        System.out.println("Printing string in reverse order: ");
        for (int i = charString.length -1;i>=0;i--){

            System.out.print(charString[i]);
        }



    }
}
