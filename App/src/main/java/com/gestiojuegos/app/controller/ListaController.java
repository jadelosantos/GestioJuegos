package com.gestiojuegos.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ListaController {
    @GetMapping("/listas")
    public String listas(){
        return "listas";
    }
}
