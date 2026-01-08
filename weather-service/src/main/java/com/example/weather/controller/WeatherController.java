package com.example.weather.controller;

import com.example.weather.dto.WeatherResponse;
import com.example.weather.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    @Autowired
    private WeatherService weatherService;

    @GetMapping("/forecast/inefficient")
    public List<WeatherResponse> getWeatherForecastInefficient(@RequestParam String city) {
        return weatherService.getWeatherForecastInefficient(city);
    }

    @GetMapping("/forecast/optimized")
    public List<WeatherResponse> getWeatherForecastOptimized(@RequestParam String city) {
        return weatherService.getWeatherForecastOptimized(city);
    }

    @GetMapping("/health")
    public String health() {
        return "Weather Service is running!";
    }
}