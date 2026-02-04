package org.example.models;

import org.example.Main;

import java.util.List;

public class WeatherResponse {

    private MainWeather main;
    private List<WeatherDescription> weather;

    public WeatherResponse() {
    }

    public WeatherResponse(MainWeather main, List<WeatherDescription> weather) {
        this.main = main;
        this.weather = weather;
    }

    public MainWeather getMain() {
        return main;
    }

    public List<WeatherDescription > getWeather() {
        return weather;
    }

}
