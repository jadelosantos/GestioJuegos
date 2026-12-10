package com.gestiojuegos.app.controller;

import com.gestiojuegos.app.model.Juego;
import com.gestiojuegos.app.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Optional;

@Controller
public class JuegoController {

    private final SteamService steamService;
    private final SteamGridDbService steamGridDbService;
    private final JuegoService juegoService;
    private final ListaJuegosService listaJuegosService;
    public JuegoController(SteamService steamService,
                           SteamGridDbService steamGridDbService,
                           JuegoService juegoService,
                           ListaJuegosService listaJuegosService) {
        this.steamService = steamService;
        this.steamGridDbService = steamGridDbService;
        this.juegoService = juegoService;
        this.listaJuegosService = listaJuegosService;

    }

    @GetMapping("/detalle")
    public String probar(@RequestParam int appid, Model model){
        Optional<Juego> resultado = juegoService.obtenerJuego(appid);

        if (resultado.isEmpty()) {
            return "juego-no-encontrado";
        }

        model.addAttribute("juego", resultado.get());
        return "detalle";
    }
}