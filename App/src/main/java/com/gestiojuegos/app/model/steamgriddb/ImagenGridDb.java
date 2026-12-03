package com.gestiojuegos.app.model.steamgriddb;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ImagenGridDb(int id,
                           String style,
                           int width,
                           int height,
                           String nsfw,
                           String humor,
                           String url,
                           String thumb) {
}
