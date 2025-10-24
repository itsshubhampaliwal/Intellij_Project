package reference;

import io.restassured.RestAssured;
//import org.testng.Assert;

import static io.restassured.RestAssured.given;

public class GetReferenceTC1 {

    public static void main(String[] args) {

        // Declare Base URI
        RestAssured.baseURI="https://reqres.in/";

        // Extract Response of get request as String
        String responseBody = RestAssured.given().when().get("api/users?page=2").then().extract().response().asString();
        System.out.println("Response Body of Get Request :- " +responseBody);


        // Extract Status code of get request as int
        int statusCode = RestAssured.given().when().get("api/users?page=2").then().extract().statusCode();
        System.out.println("Status code of Get request :- " +statusCode);

        // Extract Header of get request as String
        String header = RestAssured.given().when().get("api/users?page=2").then().extract().headers().toString();
        System.out.println("Header passed in Get request :- " +header);

        // Without header how request getting triggered and getting header got extracted ?????????

        // Validate Status Code of Get request
//        Assert.assertEquals(statusCode,200);




    }
}
