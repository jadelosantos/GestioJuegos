package com.gestiojuegos.app.service;

import com.gestiojuegos.app.model.steam.DatosJuegoSteam;
import com.gestiojuegos.app.model.steam.RespuestaSteam;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;
import org.springframework.web.client.RestClient;

import java.util.Map;
import java.util.Optional;

@Slf4j
@Service
public class SteamService {
    private final RestClient restClient;

    public SteamService() {
        this.restClient = RestClient.create("https://store.steampowered.com/api");
    }

    public Optional<DatosJuegoSteam> cargarDatosJuego(int appid) {
        Map<String, RespuestaSteam> mapa = null;
        try {
            mapa = restClient.get().uri(uriBuilder -> uriBuilder
                    .path("/appdetails")
                    .queryParam("appids", appid)
                    .queryParam("l", "spanish")
                    .queryParam("cc", "es")
                    .build()).retrieve().body(new ParameterizedTypeReference<Map<String, RespuestaSteam>>() {
            });
        } catch (HttpClientErrorException.TooManyRequests | HttpClientErrorException.Forbidden |
                 HttpServerErrorException e) {
            log.warn("Steam rechazó la petición del juego {}: {}", appid, e.getStatusCode());
        } catch (ResourceAccessException e) {
            log.warn("Fallo de red al consultar Steam para el juego {}: {}", appid, e.getMessage());
        }
        String clave = String.valueOf(appid);
        if (mapa == null || !mapa.containsKey(clave)) {
            return Optional.empty();
        }

        RespuestaSteam respuestaSteam = mapa.get(clave);

        if (!respuestaSteam.success()) {
            return Optional.empty();
        }
        return Optional.ofNullable(respuestaSteam.datosJuegoSteam());
    }
}