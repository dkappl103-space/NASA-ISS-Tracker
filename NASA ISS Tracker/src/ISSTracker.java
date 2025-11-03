import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import com.google.gson.Gson;

// Model classes for JSON mapping
class ISSResponse {
    String message;
    long timestamp;
    ISSPosition iss_position;
}

class ISSPosition {
    String latitude;
    String longitude;
}

public class ISSTracker {
    public static void main(String[] args) {
        try {
            // Connect to the Open Notify ISS API
            URL url = new URL("http://api.open-notify.org/iss-now.json");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            // Read API response using BufferedReader
            BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // Parse JSON with Gson
            Gson gson = new Gson();
            ISSResponse issData = gson.fromJson(response.toString(), ISSResponse.class);

            // Print results
            System.out.println("The ISS is currently at:");
            System.out.println("    Longitude:  " + issData.iss_position.longitude);
            System.out.println("    Latitude:  " + issData.iss_position.latitude);
            System.out.println("    Timestamp:  " + issData.timestamp);

            conn.disconnect();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
