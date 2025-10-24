package requestRepository;

public class PutRequestRepository {

    public static String baseURI() {

        String baseURI = "https://reqres.in/";

        return baseURI;
    }

    public static String resource() {

        String putResource = "api/users/2";

        return putResource;
    }

    public static String requestBody() {
        String requestBody = "{\n" +
                "    \"name\": \"Shubham_Paliwal\",\n" +
                "    \"job\": \"Software_Engineer\"\n" +
                "}";

        return requestBody;
    }
}
