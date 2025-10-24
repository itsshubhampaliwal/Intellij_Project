import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class Test {


    public static void main(String[] args) {

        RestAssured.baseURI= "https://reqres.in/";

        String response = RestAssured.given().header("Content-Type","application/json").body("{\n" +
                "    \"name\": \"morpheus\",\n" +
                "    \"job\": \"leader\"\n" +
                "}" +
                "    ").when().post("api/users").then().extract().response().asString();

        System.out.println(response);

        JsonPath jsp = new JsonPath(response);





    }
}
