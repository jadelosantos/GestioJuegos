package com.gestiojuegos.app.model.steam;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RespuestaSteam(boolean success, @JsonProperty("data") DatosJuegoSteam datosJuegoSteam) {

}