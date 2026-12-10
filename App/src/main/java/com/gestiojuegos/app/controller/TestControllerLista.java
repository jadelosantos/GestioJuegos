package com.gestiojuegos.app.controller;

import com.gestiojuegos.app.service.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestControllerLista {

    private final SteamService steamService;
    private final SteamGridDbService steamGridDbService;
    private final JuegoService juegoService;
    private final ListaJuegosService listaJuegosService;
    public TestControllerLista(SteamService steamService,
                               SteamGridDbService steamGridDbService,
                               JuegoService juegoService,
                               ListaJuegosService listaJuegosService) {
        this.steamService = steamService;
        this.steamGridDbService = steamGridDbService;
        this.juegoService = juegoService;
        this.listaJuegosService = listaJuegosService;

    }

    @GetMapping("/test-precarga")
    public String probar(/*@RequestParam int appid*/){
        listaJuegosService.cargar();
        return String.valueOf(listaJuegosService.getJuegos().size());
    }
}