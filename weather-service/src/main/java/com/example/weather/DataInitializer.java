package com.example.weather;

import com.example.weather.entity.WeatherData;
import com.example.weather.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private WeatherRepository weatherRepository;

    private final String[] cities = {"Moscow", "London", "Paris", "Berlin", "Tokyo", "New York"};
    private final String[] descriptions = {"Sunny", "Cloudy", "Rainy", "Snowy", "Windy", "Foggy"};

    @Override
    public void run(String... args) {
        System.out.println("Initializing weather data...");

        Random random = new Random();
        LocalDate startDate = LocalDate.now().minusDays(30);

        // Создаем 10,000 записей для профилирования
        for (int i = 0; i < 10000; i++) {
            WeatherData data = new WeatherData();
            data.setCity(cities[random.nextInt(cities.length)]);
            data.setDate(startDate.plusDays(random.nextInt(30)).format(DateTimeFormatter.ISO_DATE));
            data.setTemperature(-10 + random.nextDouble() * 40); // от -10 до +30
            data.setDescription(descriptions[random.nextInt(descriptions.length)]);
            data.setFeelsLike(data.getTemperature() - 2 + random.nextDouble() * 4);
            data.setHumidity(30 + random.nextDouble() * 70);
            data.setPressure(980 + random.nextDouble() * 40);
            data.setWindSpeed(random.nextDouble() * 20);

            weatherRepository.save(data);
        }

        System.out.println("Weather data initialized: " + weatherRepository.count() + " records");
    }
}