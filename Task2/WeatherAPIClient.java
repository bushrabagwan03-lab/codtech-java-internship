package Task2;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

public class WeatherAPIClient {

    public static void main(String[] args) {
        try {

            String city = "Pune";

            String apiUrl =
                "https://api.openweathermap.org/data/2.5/weather?q=Pune&appid=da0c88819dcd99aeb539849a0ea4c5db&units=metric";

           var uri = java.net.URI.create(apiUrl);
HttpURLConnection connection =
    (HttpURLConnection) uri.toURL().openConnection();


            connection.setRequestMethod("GET");

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    connection.getInputStream()));

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }

            reader.close();

            JSONObject json = new JSONObject(response.toString());

            String cityName = json.getString("name");

            double temperature =
                    json.getJSONObject("main")
                        .getDouble("temp");

            int humidity =
                    json.getJSONObject("main")
                        .getInt("humidity");

            String weather =
                    json.getJSONArray("weather")
                        .getJSONObject(0)
                        .getString("description");

            System.out.println("\n===== WEATHER REPORT =====");
            System.out.println("City       : " + cityName);
            System.out.println("Temperature: " + temperature + " °C");
            System.out.println("Humidity   : " + humidity + "%");
            System.out.println("Condition  : " + weather);
            System.out.println("==========================");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
