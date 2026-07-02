package com.dgc.climalert.client;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)

public class WeatherResponse {

    private Current current;

    public Current getCurrent() { return current; }
    public void setCurrent(Current current) { this.current = current; }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Current {

        @JsonProperty("temp_c")
        private Double temperatura;

        @JsonProperty("humidity")
        private Double humedad;

        public Double getTemperatura() { return temperatura; }
        public void setTemperatura(Double temperatura) { this.temperatura = temperatura; }

        public Double getHumedad() { return humedad; }
        public void setHumedad(Double humedad) { this.humedad = humedad; }
    }
}