package com.gestiojuegos.app.service;

import com.gestiojuegos.app.model.Juego;
import com.gestiojuegos.app.model.steam.Captura;
import com.gestiojuegos.app.model.steam.DatosJuegoSteam;
import com.gestiojuegos.app.model.steam.Genero;
import com.gestiojuegos.app.model.steamgriddb.ImagenGridDb;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class JuegoService {
    private final SteamService steamService;
    private final SteamGridDbService steamGridDbService;

    public JuegoService(SteamService steamService, SteamGridDbService steamGridDbService) {
        this.steamService = steamService;
        this.steamGridDbService = steamGridDbService;
    }

    @Cacheable(value = "juegos", unless = "#result == null")
    public Optional<Juego> obtenerJuego(int appid) {
        Optional<DatosJuegoSteam> datosJuego = steamService.cargarDatosJuego(appid);
        if (datosJuego.isEmpty()) {
            return Optional.empty();
        }
            Optional<ImagenGridDb> datosPortada = steamGridDbService.getGrid(appid);
            Optional<ImagenGridDb> datosBanner = steamGridDbService.getHero(appid);
            return Optional.of(construirJuego(datosJuego.get(), datosPortada, datosBanner));
    }

    private Juego construirJuego(DatosJuegoSteam datosJuegoSteam, Optional<ImagenGridDb> datosPortada, Optional<ImagenGridDb> datosBanner) {
        String precioComprobado;
        Integer notaMetacriticComprobada = null;
        String metacriticUrlComprobada = null;
        String fechaComprobada = null;
        boolean proximamente = false;
        List<String> listaGenerosFormateada = Collections.emptyList();
        List<Captura> capturaLimitada = Collections.emptyList();
        String portadaUrl = datosPortada.map(ImagenGridDb::url).orElse(datosJuegoSteam.headerImage());
        String heroUrl = datosBanner.map(ImagenGridDb::url).orElseGet(() -> primeraCaptura(datosJuegoSteam));
        if (datosJuegoSteam.isFree()) {
            precioComprobado = "Gratis";
        } else if(datosJuegoSteam.precio() != null){
            precioComprobado = datosJuegoSteam.precio().finalFormatted();
        }else{
            precioComprobado = "No disponible";
        }

        if (datosJuegoSteam.metacritic() != null && datosJuegoSteam.metacritic().url() != null) {
            notaMetacriticComprobada = datosJuegoSteam.metacritic().score();
            metacriticUrlComprobada = datosJuegoSteam.metacritic().url();
        }

        if (datosJuegoSteam.genero() != null && !datosJuegoSteam.genero().isEmpty()) {
            listaGenerosFormateada = datosJuegoSteam.genero().stream().map(Genero::description).toList();
        }

        if (datosJuegoSteam.captura() != null) {
            capturaLimitada = datosJuegoSteam.captura().stream().limit(6).toList();
        }

        if (datosJuegoSteam.fechaLanzamiento() != null) {
            fechaComprobada = datosJuegoSteam.fechaLanzamiento().date();
            proximamente = datosJuegoSteam.fechaLanzamiento().comingSoon();
        }

        Juego juego = new Juego(datosJuegoSteam.steamAppid(),
                datosJuegoSteam.name(),
                datosJuegoSteam.shortDescription(),
                datosJuegoSteam.requiredAge(),
                datosJuegoSteam.isFree(),
                precioComprobado,
                datosJuegoSteam.controllerSupport(),
                datosJuegoSteam.publishers(),
                datosJuegoSteam.plataformas(),
                notaMetacriticComprobada,
                metacriticUrlComprobada,
                fechaComprobada,
                proximamente,
                listaGenerosFormateada,
                capturaLimitada,
                portadaUrl,
                heroUrl);
        return juego;
    }

    private String primeraCaptura(DatosJuegoSteam datosJuegoSteam) {
        if (datosJuegoSteam.captura() == null || datosJuegoSteam.captura().isEmpty()) {
            return null;
        } else {
            return datosJuegoSteam.captura().getFirst().pathFull();
        }
    }

}
