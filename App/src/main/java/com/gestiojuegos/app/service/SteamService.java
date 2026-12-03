package com.gestiojuegos.app.service;

import com.gestiojuegos.app.model.steam.DatosJuegoSteam;
import com.gestiojuegos.app.model.steam.RespuestaSteam;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;
import java.util.Optional;


@Service
public class SteamService {
    private final RestClient restClient;

    public SteamService() {
        this.restClient = RestClient.create("https://store.steampowered.com/api");
    }

    public Optional<DatosJuegoSteam> obtenerJuego(int appid) {
        Map<String, RespuestaSteam> mapa = restClient.get().uri(uriBuilder -> uriBuilder
                .path("/appdetails")
                .queryParam("appids", appid)
                .queryParam("l", "spanish")
                .queryParam("cc", "es")
                .build()).retrieve().body(new ParameterizedTypeReference<Map<String, RespuestaSteam>>() {
        });
        String clave = String.valueOf(appid);
        if (mapa == null || !mapa.containsKey(clave)) {
            return Optional.empty();
        }

        RespuestaSteam respuestaSteam = mapa.get(clave);

        if (!respuestaSteam.success()) {
            return Optional.empty();
        } else {
            return Optional.ofNullable(respuestaSteam.datosJuegoSteam());
        }
    }
}