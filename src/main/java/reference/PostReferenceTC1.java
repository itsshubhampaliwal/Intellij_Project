package reference;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;


public class PostReferenceTC1 {

    @Test
    public static void postTC1() {

        // Declare Base URI
        RestAssured.baseURI = "https://reqres.in/";

        //Configure the request body source
        // Given : Header, Request body .
        // When : Define action Performed like get,post,patch by giving respective End point.
        // Then : Extract Response.

        String postResponseBody = RestAssured.given().header("Content-Type", "application/json").body("{\n" +
                "    \"name\": \"morpheus\",\n" +
                "    \"job\": \"leader\"\n" +
                "}").when().post("api/users").then().extract().response().asString();

        System.out.println("Response body of Post request: " + postResponseBody);

        // Extract Header of Post request as String
        String header = RestAssured.given().post("api/users").then().extract().headers().toString();
        System.out.println("Header passed in Post request :- " + header);

        // Extract Status code for Post request

        int statusCode = RestAssured.given().header("Content-Type", "application/json").body("{\n" +
                "    \"name\": \"morpheus\",\n" +
                "    \"job\": \"leader\"\n" +
                "}").when().post("api/users").getStatusCode();
        System.out.println("Status code for Post request: " + statusCode);

        // Create Json path object to extract the response body parameters
        JsonPath jsp = new JsonPath(postResponseBody);

        // Extract response body attributes
        String resName = jsp.getString("name");
        String resJob = jsp.getString("job");
        String resId = jsp.getString("id");
        String resCreatedAt = jsp.getString("createdAt");
        System.out.println("Name: " + resName);
        System.out.println("Job: " + resJob);
        System.out.println("Id: " + resId);
        System.out.println("CredtedAt: " + resCreatedAt);

        // Validating response body attributes
        Assert.assertEquals(resName, "morpheus");
        Assert.assertEquals(resJob, "leader");
//        Assert.assertEquals(resId,"");//????
//        Assert.assertEquals(resCreatedAt,"");// ????

    }
}
