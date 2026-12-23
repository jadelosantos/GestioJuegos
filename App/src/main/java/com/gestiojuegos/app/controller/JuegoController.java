package com.gestiojuegos.app.controller;

import com.gestiojuegos.app.model.Juego;
import com.gestiojuegos.app.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.beans.BeanInfo;
import java.util.Optional;

@Controller
public class JuegoController {

    private final JuegoService juegoService;
    private final BibliotecaService bibliotecaService;

    public JuegoController(JuegoService juegoService,BibliotecaService bibliotecaService) {
        this.juegoService = juegoService;
        this.bibliotecaService = bibliotecaService;
    }

    @GetMapping("/detalle")
    public String probar(@RequestParam int appid, Model model, HttpSession sesion){
        String uid = (String) sesion.getAttribute(AuthController.ATRIBUTO_UID);
        boolean jugado = uid != null && !uid.isBlank()
                && bibliotecaService.estadoJugado(uid, appid);

        model.addAttribute("jugado", jugado);

        Optional<Juego> resultado = juegoService.obtenerJuego(appid);

        if (resultado.isEmpty()) {
            return "juego-no-encontrado";
        }



        model.addAttribute("juego", resultado.get());
        return "detalle";
    }


}