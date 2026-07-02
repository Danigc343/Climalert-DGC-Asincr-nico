package com.dgc.climalert.service;

import com.dgc.climalert.client.WeatherClient;
import com.dgc.climalert.client.WeatherResponse;
import com.dgc.climalert.models.Clima;
import com.dgc.climalert.repository.ClimaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class ClimaService {

    @Autowired private WeatherClient weatherClient;
    @Autowired private ClimaRepository climaRepository;
    @Autowired private EmailService emailService;

    private LocalDateTime ultimaAlertaEnviada = null;

    @Scheduled(fixedRate = 300000)
    public void registrarClima() {
        WeatherResponse respuesta = weatherClient.obtenerClima();
        if (respuesta != null) {
            Clima clima = new Clima();
            clima.setTemperatura(respuesta.getCurrent().getTemperatura());
            clima.setHumedad(respuesta.getCurrent().getHumedad());
            clima.setFechaRegistro(LocalDateTime.now());
            climaRepository.save(clima);
        }
    }

    @Scheduled(fixedRate = 60000)
    public void procesarAlertas() {
        Clima ultimoClima = climaRepository.findTopByOrderByFechaRegistroDesc();

        if (ultimoClima != null && ultimoClima.getTemperatura() > 35 && ultimoClima.getHumedad() > 60) {
            if (ultimaAlertaEnviada == null || ultimaAlertaEnviada.isBefore(LocalDateTime.now().minusMinutes(5))) {
                enviarAlerta(ultimoClima);
                ultimaAlertaEnviada = LocalDateTime.now();
            }
        }
    }

    private void enviarAlerta(Clima clima) {
        String detalle = "Condiciones climáticas críticas: Temperatura: " + clima.getTemperatura() + "°C, Humedad: " + clima.getHumedad() + "%";
        emailService.enviarAlerta(detalle);
    }
}