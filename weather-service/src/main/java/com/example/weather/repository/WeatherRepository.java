package com.example.weather.repository;

import com.example.weather.entity.WeatherData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WeatherRepository extends JpaRepository<WeatherData, Long> {
    List<WeatherData> findByCity(String city);
    List<WeatherData> findByCityOrderByDateDesc(String city);
}