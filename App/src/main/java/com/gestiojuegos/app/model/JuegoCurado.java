package com.gestiojuegos.app.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record JuegoCurado(int appid, String nombre) {

}
