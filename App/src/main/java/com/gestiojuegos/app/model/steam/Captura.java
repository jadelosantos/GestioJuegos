package com.gestiojuegos.app.model.steam;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public record Captura(int id,
                      @JsonProperty("path_thumbnail") String pathThumbnail,
                      @JsonProperty("path_full") String pathFull) {

}