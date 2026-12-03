package com.gestiojuegos.app.model.steamgriddb;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record RespuestaGridDb(boolean success, List<ImagenGridDb> data) {}
