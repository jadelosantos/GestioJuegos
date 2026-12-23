package com.gestiojuegos.app.controller;

import com.gestiojuegos.app.model.Juego;
import com.gestiojuegos.app.service.BibliotecaService;
import com.gestiojuegos.app.service.CatalogoService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Set;

@Controller
public class HomeController {

    private final CatalogoService catalogoService;
    private final BibliotecaService bibliotecaService;
    private static final int TAMANIOPAGINA = 6;

    public HomeController(CatalogoService catalogoService,BibliotecaService bibliotecaService) {
        this.catalogoService = catalogoService;
        this.bibliotecaService = bibliotecaService;
    }

    @GetMapping("/")
    public String home(@RequestParam(required = false) String genero,
                       @RequestParam(defaultValue = "0") int pagina, Model model, HttpServletRequest request) {
        Set<Integer> jugados = Set.of();
        HttpSession sesion = request.getSession(false);

        if (sesion != null) {
            String uid = (String) sesion.getAttribute(AuthController.ATRIBUTO_UID);
            if (uid != null && !uid.isBlank()) {
                jugados = bibliotecaService.obtenerJugados(uid);
            }
        }

        List<Juego> juegos = catalogoService.obtenerCatalogo();
        List<String> generos = catalogoService.obtenerGeneros();
        if(genero != null && !genero.isBlank()){
            juegos = catalogoService.filtrarJuegosPorGenero(juegos,genero);
        }else{
            genero = null;
        }
        int totalPaginas = (juegos.size() + TAMANIOPAGINA - 1) / TAMANIOPAGINA;
        int paginaProtegida = Math.clamp(pagina, 0, Math.max(0, totalPaginas - 1));
        List<Juego> listaPaginada = catalogoService.calcularPaginacion(juegos,paginaProtegida,TAMANIOPAGINA);
        model.addAttribute("juegos", listaPaginada);
        model.addAttribute("generos", generos);
        model.addAttribute("jugados", jugados);
        model.addAttribute("generoActual", genero);
        model.addAttribute("paginaActual", paginaProtegida);
        model.addAttribute("totalPaginas", totalPaginas);
        return "catalogo";
    }

}