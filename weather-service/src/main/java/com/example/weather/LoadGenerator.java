package com.example.weather;

import org.springframework.web.client.RestTemplate;

public class LoadGenerator {

    private static final String[] CITIES = {"Moscow", "London", "Paris", "Berlin", "Tokyo", "New York"};
    private static final String BASE_URL = "http://localhost:8080/api/weather";

    public static void main(String[] args) {
        RestTemplate restTemplate = new RestTemplate();

        System.out.println("Starting load test...");

        // Генерируем нагрузку: 1000 запросов
        for (int i = 0; i < 1000; i++) {
            String city = CITIES[i % CITIES.length];
            String url = BASE_URL + "/forecast/inefficient?city=" + city;

            try {
                String response = restTemplate.getForObject(url, String.class);
                if (i % 100 == 0) {
                    System.out.println("Request " + i + " to city " + city + " completed");
                }
            } catch (Exception e) {
                System.err.println("Error in request " + i + ": " + e.getMessage());
            }
        }

        System.out.println("Load test completed!");
    }
}