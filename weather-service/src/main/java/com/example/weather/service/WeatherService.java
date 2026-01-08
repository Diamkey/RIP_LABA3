package com.example.weather.service;

import com.example.weather.dto.WeatherResponse;
import com.example.weather.entity.WeatherData;
import com.example.weather.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class WeatherService {

    @Autowired
    private WeatherRepository weatherRepository;

    // НЕЭФФЕКТИВНЫЙ МЕТОД (для профилирования)
    public List<WeatherResponse> getWeatherForecastInefficient(String city) {
        // 1. Получаем ВСЕ данные по городу
        List<WeatherData> allData = weatherRepository.findByCity(city);

        // 2. Создаем промежуточный список (лишняя аллокация)
        List<WeatherData> filteredData = new ArrayList<>();

        // 3. Фильтрация в памяти (неэффективно)
        for (WeatherData data : allData) {
            // Множественные преобразования строк
            String formattedDate = formatDateInefficient(data.getDate());
            // Избыточные проверки
            if (isValidWeatherData(data) && isRecentDate(formattedDate)) {
                filteredData.add(data);
            }
        }

        // 4. Первая сортировка по температуре
        filteredData.sort((d1, d2) -> d2.getTemperature().compareTo(d1.getTemperature()));

        // 5. Вторая сортировка по дате (избыточно!)
        filteredData.sort((d1, d2) -> d2.getDate().compareTo(d1.getDate()));

        // 6. Создаем DTO с лишними преобразованиями
        List<WeatherResponse> response = new ArrayList<>();
        for (WeatherData data : filteredData) {
            // Создание новых строк для каждого поля
            WeatherResponse dto = new WeatherResponse();
            dto.setCity(data.getCity().toUpperCase());  // лишнее преобразование
            dto.setDate(formatDateInefficient(data.getDate()));
            dto.setTemperature(convertTemperature(data.getTemperature()));
            dto.setDescription(data.getDescription());
            dto.setFeelsLike(convertTemperature(data.getFeelsLike()));
            dto.setHumidity(roundValue(data.getHumidity()));
            dto.setPressure(roundValue(data.getPressure()));
            dto.setWindSpeed(roundValue(data.getWindSpeed()));
            response.add(dto);
        }

        // 7. Еще одна фильтрация (избыточно)
        List<WeatherResponse> finalList = response.stream()
                .filter(r -> r.getTemperature() > 10.0)
                .collect(Collectors.toList());

        // 8. Снова сортируем (TimSort будет виден в профиле)
        finalList.sort(Comparator.comparing(WeatherResponse::getDate).reversed());

        return finalList;
    }

    // Неэффективное форматирование даты
    private String formatDateInefficient(String date) {
        // Создание нового форматтера каждый раз
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate localDate = LocalDate.parse(date, formatter);
        return localDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    // Лишние преобразования
    private Double convertTemperature(Double temp) {
        // Избыточные вычисления
        return Math.round((temp * 9/5 + 32) * 100.0) / 100.0; // в Фаренгейты
    }

    // Лишние вычисления
    private Double roundValue(Double value) {
        return Math.round(value * 100.0) / 100.0;
    }

    private boolean isValidWeatherData(WeatherData data) {
        // Множественные проверки
        return data != null &&
                data.getTemperature() != null &&
                data.getTemperature() > -50 &&
                data.getTemperature() < 60 &&
                data.getHumidity() != null &&
                data.getHumidity() >= 0 &&
                data.getHumidity() <= 100;
    }

    private boolean isRecentDate(String date) {
        // Лишние парсинги
        LocalDate parsedDate = LocalDate.parse(date, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
        return parsedDate.isAfter(LocalDate.now().minusMonths(1));
    }

    // ОПТИМИЗИРОВАННЫЙ МЕТОД (реализуем позже)
    public List<WeatherResponse> getWeatherForecastOptimized(String city) {
        // Пока возвращаем пустой список
        return Collections.emptyList();
    }
}