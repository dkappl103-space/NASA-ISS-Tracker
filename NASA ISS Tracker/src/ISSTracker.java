import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

//Connects to the Open Notify API to get the current position of the ISS
//Sometimes this code has a connection time out, pretty sure that's a network issue.

public class ISSTracker {
    public static void main(String[] args) {
        try {

            //Connect to the Open Notify ISS API, so I can get the location
            URL url = new URL("http://api.open-notify.org/iss-now.json");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            //Read response using BufferedReader to read things from the API response.
            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            //closed the reader
            reader.close();
            conn.disconnect();

           //Removes all the white space from the string so that the split can actually work
            String json = response.toString().replaceAll("\\s", "");

            //Pull the information from the string
            String latitude = json.split("\"latitude\":\"")[1].split("\"")[0];
            String longitude = json.split("\"longitude\":\"")[1].split("\"")[0];
            String timestamp = json.split("\"timestamp\":")[1].split(",")[0];

            //Prints out the information you need to know inside the console
            System.out.println("The ISS is currently at:");
            System.out.println("    Longitude:  " + longitude);
            System.out.println("    Latitude:   " + latitude);
            System.out.println("    Timestamp:  " + timestamp);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
