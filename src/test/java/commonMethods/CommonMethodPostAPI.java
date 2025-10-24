package commonMethods;

import io.restassured.RestAssured;

public class CommonMethodPostAPI {

    // // Method for extracting Post API Status Code
    public static int PostStatusCodeExtractor(String baseURI, String resource, String requestBody ){

        RestAssured.baseURI= baseURI;

        int statusCode =  RestAssured.given().header("Content-Type","application/json").
                          body(requestBody).when().post(resource).then().extract().statusCode();

        return statusCode;
    }

    // Method for extracting Post API Response
    public static String PostResponseBodyExtractor(String baseURI, String resource, String requestBody ){

        RestAssured.baseURI= baseURI;

        String responseBody =  RestAssured.given().header("Content-Type","application/json").
                body(requestBody).when().post(resource).then().extract().response().asString();

        return responseBody;
    }


}
