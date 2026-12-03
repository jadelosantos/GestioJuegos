package com.gestiojuegos.app.model.steam;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosJuegoSteam(String type, String name, @JsonProperty("steam_appid") int steamAppid,
                              @JsonProperty("required_age") String requiredAge, @JsonProperty("is_free") boolean isFree,
                              @JsonProperty("controller_support") String controllerSupport,
                              @JsonProperty("short_description") String shortDescription,
                              @JsonProperty("header_image") String headerImage, List<String> publishers, @JsonProperty("price_overview") Precio precio,
                              @JsonProperty("platforms") Plataformas plataformas, Metacritic metacritic, @JsonProperty("release_date") FechaLanzamiento fechaLanzamiento,
                              @JsonProperty("genres") List<Genero> genero, @JsonProperty("screenshots") List<Captura> captura) {

}