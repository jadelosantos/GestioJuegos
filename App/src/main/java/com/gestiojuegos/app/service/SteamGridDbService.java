package com.gestiojuegos.app.service;

import com.gestiojuegos.app.config.SteamGridDbProperties;
import com.gestiojuegos.app.model.steamgriddb.ImagenGridDb;
import com.gestiojuegos.app.model.steamgriddb.RespuestaGridDb;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;
import java.util.Optional;

@Service
public class SteamGridDbService {
    private final RestClient restClient;

    public SteamGridDbService(SteamGridDbProperties props) {
        this.restClient = RestClient.builder().baseUrl("https://www.steamgriddb.com/api/v2").defaultHeader("Authorization","Bearer " + props.apiKey()).build();
    }

    private Optional<ImagenGridDb> imagenesJuego(int appid, String ruta, Map<String, String> parametros) {
        RespuestaGridDb resultado = restClient.get().uri(uriBuilder -> {
            uriBuilder.path(ruta);
            uriBuilder.queryParam("nsfw","false");
            uriBuilder.queryParam("humor","false");
            uriBuilder.queryParam("types","static");
            for (Map.Entry<String, String> entrada : parametros.entrySet()) {
                uriBuilder.queryParam(entrada.getKey(), entrada.getValue());
            }
            return uriBuilder.build(appid);
        }).retrieve().body(RespuestaGridDb.class);

        if (resultado == null || resultado.data() == null || resultado.data().isEmpty() || !resultado.success()) {
            return Optional.empty();
        }
        return Optional.of(resultado.data().getFirst());
    }

    public Optional<ImagenGridDb> getGrid(int appid){
        String ruta = "/grids/steam/{appid}";
        Map<String,String> parametros = Map.of("dimensions","600x900");
        return imagenesJuego(appid,ruta,parametros);
    }

    public Optional<ImagenGridDb> getHero(int appid){
        String ruta = "/heroes/steam/{appid}";
        Map<String,String> parametros = Map.of("dimensions","1920x620","styles","alternate");
        return imagenesJuego(appid,ruta,parametros);
    }

}
