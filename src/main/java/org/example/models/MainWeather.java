package org.example.models;

public class MainWeather {
    private double temp;
    private int humidity;

    public MainWeather() {
    }

    public MainWeather(double temp, int humidity) {
        this.temp = temp;
        this.humidity = humidity;
    }

    public double getTemp() {
        return temp;
    }

    public int getHumidity() {
        return humidity;
    }
}
