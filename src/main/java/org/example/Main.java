package org.example;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        weatherMenu();
    }

        public static void weatherMenu () {
            final Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.println("--------------------------------");
                System.out.println(" Weather Menu");
                System.out.println("Please select a city: ");
                System.out.println("--------------------------------");

                System.out.println("1. Tokyo");
                System.out.println("2. New York");
                System.out.println("3. London");
                System.out.println("4. Sydney");
                System.out.println("5. Exit");

                String choice = scanner.nextLine();

                if (choice.equals("1")) {
                    WeatherService.getWeather("Tokyo");
                } else if (choice.equals("2")) {
                    WeatherService.getWeather("New York");
                } else if (choice.equals("3")) {
                    WeatherService.getWeather("London");
                } else if (choice.equals("4")) {
                    WeatherService.getWeather("Sydney");
                } else if (choice.equals("5")) {
                    System.out.println("Goodbye!");
                    break;
                } else {
                    System.out.println("Invalid choice. Please try again.");
                }

            }
        }
    }