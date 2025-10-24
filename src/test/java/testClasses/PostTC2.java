package testClasses;

import commonMethods.CommonMethodUtilities;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import requestRepository.PostRequestRepository;

import java.io.IOException;

public class PostTC2 {

    // orchestrator method to hit API until it get desired status ( using for loop )
    // And when desired status is fetched then extract the response ( if condition )
    // And then validate response body and status code. ( responseBodyValidator method )
    // calling method to collect evidence ( CommonMethodUtilities.evidenceFileCreator )

    public static void orchestrator() throws IOException {

        String requestBody = PostRequestRepository.postRequestTC2();
        String baseURI = PostRequestRepository.baseURI();
        String resource = PostRequestRepository.postResource();
        int statusCode = 0;
        String responseBody = null;

        for (int i = 0; i < 5; i++) {

            RestAssured.baseURI = baseURI;
            statusCode = RestAssured.given().header("Content-Type", "application/json").body(requestBody).when().post(resource).getStatusCode();
            if (statusCode == 201) {

                responseBody = RestAssured.given().header("Content-Type", "application/json").body(requestBody).when().post(resource).then().extract().response().asString();
            } else {
                System.out.println("Status code found " + statusCode + " in iteration " + i);
            }

        }
        Assert.assertEquals(statusCode,201);
        responseBodyValidator(responseBody);
        CommonMethodUtilities.evidenceFileCreator("Evidence_For_Post_TC2",requestBody,responseBody);
    }

    public static void responseBodyValidator(String responseBody){

        JsonPath jsp = new JsonPath(responseBody);

        String name = jsp.getString("name");
        String job = jsp.getString("job");
        String id = jsp.getString("id");
        String createdAt = jsp.getString("createdAt");

        System.out.println("Response attributes for PostTC2"+"\nName: "+ name +"\nJob: "+job+"\nID: "+id+"\nCreatedAt: "+createdAt );

        Assert.assertEquals(name,"Neo");
        Assert.assertEquals(job,"Hero");
        Assert.assertNotEquals(id,null);
    }
}

