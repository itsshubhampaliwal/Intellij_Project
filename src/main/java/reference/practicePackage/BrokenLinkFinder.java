package reference.practicePackage;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class BrokenLinkFinder {
    public static void main(String[] args) {
        String url = "https://www.youtub.com/"; // Replace with the URL to check

        try {
            HttpURLConnection connection = (HttpURLConnection) new URL(url).openConnection();
            connection.setRequestMethod("HEAD");

            int responseCode = connection.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                System.out.println("The link is valid.");
            } else {
                System.out.println("The link is broken. Response Code: " + responseCode);
            }
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
