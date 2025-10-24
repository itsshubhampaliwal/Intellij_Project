package reference;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class PutReferenceTC1 {

    public static void main(String[] args) {

        RestAssured.baseURI= "https://reqres.in/";

        String putResponse = RestAssured.given().header("Content-Type", "application/json").body("{\n" +
                "    \"name\": \"Shubham_Paliwal\",\n" +
                "    \"job\": \"Software_Engineer\"\n" +
                "}").when().put("api/users/2").then().extract().response().asString();

        // Without header also getting response ????? Only ("updatedAt":"2023-06-05T05:44:58.130Z") got in response ???

        System.out.println("Response of Put request: "+ putResponse);

        //Parsing response by creating Json path object

        JsonPath jsp = new JsonPath(putResponse);
        String resName = jsp.getString("name");
        //String resId = jsp.getString("id");
        String resJob = jsp.getString("job");
        String resUpdatedAt = jsp.getString("updatedAt");
        System.out.println("Name= "+ resName+ " Job= "+resJob+" Updated At= "+ resUpdatedAt);

        // Extract Status code
        int statusCode = RestAssured.given().when().put("api/users/2").getStatusCode(); //Why body is not given to extract  status code and getting 200???????????
        System.out.println("Status Code: "+statusCode);

        // Extract Header
        String header = RestAssured.given().when().put("api/users/2").then().extract().headers().toString();
        System.out.println("Header: \n"+header);

        // diff btw toString and asString ???? and why asString is not coming for header



    }
}
