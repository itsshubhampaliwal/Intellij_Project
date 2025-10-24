package requestRepository;


import commonMethods.GetData;

import java.io.IOException;
import java.util.ArrayList;

public class PostRequestRepository {

    // Storing baseURI
    public static String baseURI(){

        String baseURI = "https://reqres.in/";

        return baseURI;
    }

    // Storing Post request Resource
    public static String postResource(){

        String postResource = "api/users";

        return postResource;
    }



    // Storing Post request Body for TC-1
    public static String postRequestTC1() throws IOException {

        ArrayList<String> data = GetData.getExcelData("POST","TC2");
        System.out.println(data);
        String name = data.get(2);
        String job = data.get(3);

        String requestBody = "{\n" +
                "    \"name\": \""+name+"\",\n" +
                "     \"job\":  \""+job+"\"\n" +
                "}";

        return requestBody;
    }

    //  Storing Post request Body for TC-2
    public static String postRequestTC2(){

        String requestBody = "{\n" +
                "    \"name\": \"Neo\",\n" +
                "    \"job\": \"Hero\"\n" +
                "}";

        return requestBody;
    }


}
