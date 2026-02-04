package org.example;

import org.example.models.WeatherResponse;
import org.springframework.web.client.RestTemplate;

public class WeatherService {

    public static void getWeather(String city) {

        RestTemplate restTemplate = new RestTemplate();
        String apiKey = System.getenv("OPENWEATHER_API_KEY");

        String url="https://api.openweathermap.org/data/2.5/weather?q=" + city + "&appid=" + apiKey +
                "&units=metric";
        WeatherResponse weatherResponse = restTemplate.getForObject(url, WeatherResponse.class);


        System.out.println("Current weather in " + city + ":");
        System.out.println("Temperature: " + weatherResponse.getMain().getTemp() + " °C");
        System.out.println("Humidity: " + weatherResponse.getMain().getHumidity() + " %");
        System.out.println("Description: " + weatherResponse.getWeather().get(0).getDescription());

    }
}
