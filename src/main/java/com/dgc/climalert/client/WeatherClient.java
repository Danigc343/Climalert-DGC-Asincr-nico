package com.dgc.climalert.client;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class WeatherClient {
    private final RestTemplate restTemplate = new RestTemplate();

    @Value("${WEATHER_API_URL}")
    private String URL;

    public WeatherResponse obtenerClima() {
        return restTemplate.getForObject(URL, WeatherResponse.class);
    }
}