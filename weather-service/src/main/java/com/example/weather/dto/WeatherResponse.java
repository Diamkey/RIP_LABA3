package com.example.weather.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeatherResponse {
    private String city;
    private String date;
    private Double temperature;
    private String description;
    private Double feelsLike;
    private Double humidity;
    private Double pressure;
    private Double windSpeed;
}