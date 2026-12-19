
package com.gestiojuegos.app.controller;

import com.gestiojuegos.app.model.Lista;
import com.gestiojuegos.app.service.ListaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class ListaController {

    private final ListaService listaService;

    public ListaController(ListaService listaService) {
        this.listaService = listaService;
    }

    @GetMapping("/listas")
    public String listas(HttpSession sesion, Model model) {
        String uid = (String) sesion.getAttribute(AuthController.ATRIBUTO_UID);
        List<Lista> listas = listaService.listarLista(uid);
        model.addAttribute("listas", listas);
        return "listas";
    }
}