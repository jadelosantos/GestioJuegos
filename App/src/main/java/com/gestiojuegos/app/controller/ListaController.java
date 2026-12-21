
package com.gestiojuegos.app.controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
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

    @PostMapping("/listas")
    public String crearLista(
            @RequestParam String nombre,
            @RequestParam(required = false) String descripcion,
            HttpSession sesion,
            RedirectAttributes redirectAttributes) {

        String uid = (String) sesion.getAttribute(AuthController.ATRIBUTO_UID);

        try {
            listaService.crearLista(uid, nombre, descripcion);
            redirectAttributes.addFlashAttribute("mensaje", "Lista creada correctamente");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/listas";
    }

    @PostMapping("/listas/borrar")
    public String borrarLista(@RequestParam String idLista,
            HttpSession sesion,
            RedirectAttributes redirectAttributes) {

        String uid = (String) sesion.getAttribute(AuthController.ATRIBUTO_UID);

        try {
            listaService.borrarLista(uid,idLista);
            redirectAttributes.addFlashAttribute("mensaje", "Lista borrada correctamente");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/listas";
    }
}