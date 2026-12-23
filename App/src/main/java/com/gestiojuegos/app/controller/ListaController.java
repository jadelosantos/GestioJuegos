
package com.gestiojuegos.app.controller;

import com.gestiojuegos.app.model.Juego;
import com.gestiojuegos.app.service.BibliotecaService;
import com.gestiojuegos.app.service.JuegoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.gestiojuegos.app.model.Lista;
import com.gestiojuegos.app.service.ListaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.*;

@Controller
public class ListaController {

    private final ListaService listaService;
    private final JuegoService juegoService;
    private final BibliotecaService bibliotecaService;

    public ListaController(ListaService listaService, JuegoService juegoService, BibliotecaService bibliotecaService) {
        this.listaService = listaService;
        this.juegoService = juegoService;
        this.bibliotecaService = bibliotecaService;
    }

    @GetMapping("/listas")
    public String listas(HttpSession sesion, Model model) {
        String uid = (String) sesion.getAttribute(AuthController.ATRIBUTO_UID);
        List<Lista> listas = listaService.listarLista(uid);
        model.addAttribute("listas", listas);
        Map<String, List<Juego>> juegosPorLista = new HashMap<>();

        for (Lista lista : listas) {
            List<Juego> juegos = lista.gameIds().stream()
                    .map(juegoService::obtenerJuego)
                    .flatMap(Optional::stream)
                    .toList();

            juegosPorLista.put(lista.id(), juegos);
        }
        Set<Integer> jugados = bibliotecaService.obtenerJugados(uid);
        model.addAttribute("jugados", jugados);
        model.addAttribute("juegosPorLista", juegosPorLista);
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
            listaService.borrarLista(uid, idLista);
            redirectAttributes.addFlashAttribute("mensaje", "Lista borrada correctamente");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/listas";
    }

    @PostMapping("/listas/actualizar")
    public String actualizarLista(
            @RequestParam String nombre,
            @RequestParam(required = false) String descripcion,
            @RequestParam String idLista,
            HttpSession sesion,
            RedirectAttributes redirectAttributes) {

        String uid = (String) sesion.getAttribute(AuthController.ATRIBUTO_UID);

        try {
            listaService.actualizarLista(uid, idLista, nombre, descripcion);
            redirectAttributes.addFlashAttribute("mensaje", "Lista Actualizada correctamente");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/listas";
    }

    @PostMapping("/listas/agregarJuego")
    public String agregarJuego(
            @RequestParam String idLista,
            @RequestParam int appid,
            HttpSession sesion,
            RedirectAttributes redirectAttributes) {

        String uid = (String) sesion.getAttribute(AuthController.ATRIBUTO_UID);

        try {
            listaService.agregarJuego(uid, idLista, appid);
            redirectAttributes.addFlashAttribute("mensaje", "Lista Actualizada correctamente");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/listas";
    }

    @PostMapping("/listas/quitarJuego")
    public String quitarJuego(
            @RequestParam String idLista,
            @RequestParam int appid,
            HttpSession sesion,
            RedirectAttributes redirectAttributes) {

        String uid = (String) sesion.getAttribute(AuthController.ATRIBUTO_UID);

        try {
            listaService.quitarJuego(uid, idLista, appid);
            redirectAttributes.addFlashAttribute("mensaje", "Lista Actualizada correctamente");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/listas";
    }

    @PostMapping("/listas/marcarJuego")
    public String marcarJuego(@RequestParam int appid, HttpSession sesion, RedirectAttributes redirectAttributes) {
        String uid = (String) sesion.getAttribute(AuthController.ATRIBUTO_UID);
        try {
            bibliotecaService.marcarJugado(uid, appid);
            redirectAttributes.addFlashAttribute("mensaje", "Juego Marcado correctamente");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/listas";
    }

    @PostMapping("/listas/desmarcarJuego")
    public String desmarcarJuego(@RequestParam int appid, HttpSession sesion, RedirectAttributes redirectAttributes) {
        String uid = (String) sesion.getAttribute(AuthController.ATRIBUTO_UID);
        try {
            bibliotecaService.desmarcarJugado(uid, appid);
            redirectAttributes.addFlashAttribute("mensaje", "Juego Desmarcado correctamente");
        } catch (IllegalArgumentException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/listas";
    }


}