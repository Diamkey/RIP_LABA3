package com.example.weather.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "weather_data")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class WeatherData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String city;
    private String date;           // в формате "yyyy-MM-dd"
    private Double temperature;    // температура
    private Double humidity;       // влажность
    private Double pressure;       // давление
    private String description;    // описание погоды

    @Column(name = "feels_like")
    private Double feelsLike;      // ощущается как

    @Column(name = "wind_speed")
    private Double windSpeed;      // скорость ветра
}