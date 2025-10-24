package reference.practicePackage;

public class RemoveZeros {
        public static String removeFirstTwoZeros(String str) {
            return str.replaceFirst("00","");
        }

        public static void main(String[] args) {
            String inputString = "0012300";
            String result = removeFirstTwoZeros(inputString);
            System.out.println(result);
        }
    }

