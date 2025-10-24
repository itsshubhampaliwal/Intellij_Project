package commonMethods;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class CommonMethodUtilities {

    public static void evidenceFileCreator(String fileName, String request, String response) throws IOException {


        File newTextFile = new File("C:\\Users\\HP\\Desktop\\RestAssured_2023\\RestAssuredEvidence\\" + fileName + ".txt");

        if (newTextFile.createNewFile()) {

            FileWriter dataWriter = new FileWriter(newTextFile);
            dataWriter.write("Request body sent: \n" + request + "\n\n");
            dataWriter.write("Response fetched: \n" + response);
            dataWriter.close();
            System.out.println("Text file created and Request and response data saved in:  " + fileName);
        }else {
            System.out.println(fileName +" already exist please take a backup of it ");
        }
    }


}
