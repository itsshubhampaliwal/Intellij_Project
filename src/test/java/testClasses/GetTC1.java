package testClasses;

import commonMethods.CommonMethodUtilities;
import io.restassured.RestAssured;
import org.testng.Assert;
import org.testng.annotations.Test;
import requestRepository.GetRequestRepository;

import java.io.IOException;

public class GetTC1 {

    //@Test
    public static void orchestrator() throws IOException {

        String baseURI = GetRequestRepository.baseURI();
        String resource = GetRequestRepository.postResource();
        int statusCode =0;
        String responseBody=null;

        for (int i =0;i<5;i++){
            RestAssured.baseURI="https://reqres.in/";
            statusCode = RestAssured.given().when().get(resource).getStatusCode();
            if(statusCode==200){
                responseBody = RestAssured.given().when().get(resource).then().extract().response().asString();

            }else {
                System.out.println("Status code found " + statusCode + " in iteration " + i);
            }
        }
        CommonMethodUtilities.evidenceFileCreator("Evidence_For_GetTC1","No request Body passed in get request",responseBody);
        Assert.assertEquals(statusCode,200);
    }




    }

