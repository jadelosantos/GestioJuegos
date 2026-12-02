package com.gestiojuegos.app.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "steamgriddb")
public record SteamGridDbProperties(String apiKey) {

}
