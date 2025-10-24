package requestRepository;

public class GetRequestRepository {

    public static String baseURI(){

        String baseURI = "https://reqres.in/";

        return baseURI;
    }

    // Storing Post request Resource
    public static String postResource(){

        String postResource = "api/users?page=2";

        return postResource;
    }

}
