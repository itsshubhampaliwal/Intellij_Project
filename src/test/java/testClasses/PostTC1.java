package testClasses;

import commonMethods.CommonMethodPostAPI;
import commonMethods.CommonMethodUtilities;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import requestRepository.PostRequestRepository;

import java.io.IOException;

public class PostTC1 {

    // orchestrator method to hit API until it get desired status ( using for loop )
    // And when desired status is fetched then extract the response ( if condition )
    // And then validate response body and status code. ( responseBodyValidator method )
    // calling method to collect evidence ( CommonMethodUtilities.evidenceFileCreator )
    public static void orchestrator() throws IOException {

        int statusCode=0;
        String baseURI = PostRequestRepository.baseURI();
        String postResource = PostRequestRepository.postResource();
        String requestBody = PostRequestRepository.postRequestTC1();
        String responseBody=null;

        for ( int i =0;i<5;i++) {

            statusCode = CommonMethodPostAPI.PostStatusCodeExtractor(baseURI, postResource, requestBody);

            if(statusCode==201){
                responseBody = CommonMethodPostAPI.PostResponseBodyExtractor(baseURI,postResource,requestBody);
                responseBodyValidator(responseBody);
                break;
            }else {
                System.out.println("Status code found " + statusCode+ " in iteration " + i);
            }
        }
        // Collecting Evidence int txt file by calling method evidenceFileCreator of CommonMethodUtilities class
        CommonMethodUtilities.evidenceFileCreator("Evidence_For_Post_TC1", requestBody,responseBody);

        // Validating status code
        Assert.assertEquals(statusCode,201);
    }

    // Parsing and Validating response body
    public static void responseBodyValidator(String body){

        JsonPath jsp = new JsonPath(body);

        String name = jsp.getString("name");
        String id = jsp.getString("id");
        String job = jsp.getString("job");
        String createdAt = jsp.getString("createdAt");

        System.out.println("Response attributes for PostTC1"+"\nName: "+ name + "\nId:"+ id + "\nJob:" + job + "\nCreatedAt: "+ createdAt  );

        //Assert.assertEquals(name,"morpheus");
        Assert.assertNotEquals(id,null);
        //Assert.assertEquals(job,"leader");

    }
}
