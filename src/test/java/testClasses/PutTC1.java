package testClasses;

import commonMethods.CommonMethodUtilities;
import io.restassured.RestAssured;
import org.testng.Assert;
import requestRepository.PutRequestRepository;

import java.io.IOException;

public class PutTC1 {

    public static void orchestrator() throws IOException {

        String baseURI = PutRequestRepository.baseURI();
        String resource = PutRequestRepository.resource();
        String requestBody = PutRequestRepository.requestBody();
        int statusCode=0;
        String responseBody=null;

        for (int i=0;i<5;i++){


            try {
                RestAssured.baseURI =baseURI;
                statusCode = RestAssured.given().header("Content-Type", "application/json").body(requestBody).when().put(resource).getStatusCode();

            }catch (Exception e){
                System.out.println(e);
            }
//            statusCode = RestAssured.given().header("Content-Type", "application/json").body(requestBody).when().put(resource).getStatusCode();

            if(statusCode==200){

                responseBody = RestAssured.given().header("Content-Type", "application/json").
                        body(requestBody).when().put(resource).then().extract().response().asString();

            }else {
                System.out.println("Please retry as status code is not correct in iteration: "+ i);
            }
        }
        Assert.assertEquals(statusCode,200);
        CommonMethodUtilities.evidenceFileCreator("Evidence_For_PutTC1",requestBody,responseBody);
    }
}
