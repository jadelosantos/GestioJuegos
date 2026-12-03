package com.gestiojuegos.app.model.steam;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record FechaLanzamiento(@JsonProperty("coming_soon") boolean comingSoon, String date) {

}