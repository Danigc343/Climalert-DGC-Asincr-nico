package com.dgc.climalert;

import com.dgc.climalert.client.WeatherClient;
import com.dgc.climalert.client.WeatherResponse;
import com.dgc.climalert.models.Clima;
import com.dgc.climalert.repository.ClimaRepository;
import com.dgc.climalert.service.ClimaService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

@SpringBootTest
class ClimalertApplicationTests {

    @Autowired private WeatherClient weatherClient;
    @Autowired private ClimaRepository climaRepository;
    @Autowired private ClimaService climaService;

    @BeforeEach
    void setUp() {
        climaRepository.deleteAll();
    }

    @Test
    void testConexionConApi() {
        WeatherResponse respuesta = weatherClient.obtenerClima();

        assertNotNull(respuesta, "La API debería devolver un objeto");
        assertNotNull(respuesta.getCurrent(), "La sección 'current' no debe estar vacía");

        System.out.println("--- Datos obtenidos de WeatherAPI ---");
        System.out.println("Temperatura: " + respuesta.getCurrent().getTemperatura() + " °C");
        System.out.println("Humedad: " + respuesta.getCurrent().getHumedad() + " %");
        System.out.println("--------------------------------------");
    }

    @Test
    void testRecuperarDosRegistrosEspecificos() {
        Clima clima1 = new Clima();
        clima1.setTemperatura(20.0);
        clima1.setHumedad(50.0);
        clima1.setFechaRegistro(LocalDateTime.now().minusMinutes(10));
        climaRepository.save(clima1);

        Clima clima2 = new Clima();
        clima2.setTemperatura(30.0);
        clima2.setHumedad(60.0);
        clima2.setFechaRegistro(LocalDateTime.now());
        climaRepository.save(clima2);

        java.util.List<Clima> lista = climaRepository.findAllByOrderByFechaRegistroAsc();

        assertTrue(lista.size() >= 2, "Deberían existir al menos 2 registros");

        Clima primerRecuperado = lista.get(lista.size() - 2);
        Clima segundoRecuperado = lista.get(lista.size() - 1);

        assertEquals(20.0, primerRecuperado.getTemperatura(), "La temperatura del primero no coincide");
        assertEquals(50.0, primerRecuperado.getHumedad(), "La humedad del primero no coincide");

        assertEquals(30.0, segundoRecuperado.getTemperatura(), "La temperatura del segundo no coincide");
        assertEquals(60.0, segundoRecuperado.getHumedad(), "La humedad del segundo no coincide");
    }

    @Test
    void testEnviarEmail() {
        Clima climaCritico = new Clima();
        climaCritico.setTemperatura(40.0);
        climaCritico.setHumedad(80.0);
        climaCritico.setFechaRegistro(LocalDateTime.now());
        climaRepository.save(climaCritico);

        climaService.procesarAlertas();
    }
}