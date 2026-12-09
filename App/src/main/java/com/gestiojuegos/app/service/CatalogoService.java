package com.gestiojuegos.app.service;

import com.gestiojuegos.app.model.Juego;
import com.gestiojuegos.app.model.JuegoCurado;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CatalogoService {
    private final ListaJuegosService listaJuegosService;
    private final JuegoService juegoService;

    public CatalogoService(ListaJuegosService listaJuegosService, JuegoService juegoService) {
        this.listaJuegosService = listaJuegosService;
        this.juegoService = juegoService;
    }

    public List<Juego> obtenerCatalogo(){
        List<Juego> listaJuegosFormateados = new ArrayList<>();
        for(JuegoCurado juego : listaJuegosService.getJuegos()){
            juegoService.obtenerJuego(juego.appid()).ifPresent(juego1 -> listaJuegosFormateados.add(juego1));
        }
        return listaJuegosFormateados;
    }

    public List<String> obtenerGeneros(){
        List<String> generos = new ArrayList<>();
        for(Juego juego : obtenerCatalogo()){
            generos.addAll(juego.generos());
        }
        return generos.stream().distinct().sorted().toList();
    }

    public List<Juego> filtrarJuegosPorGenero(List<Juego> juegos, String genero){
        List<Juego> listaFiltrada = new ArrayList<>();
        for(Juego juego : juegos){
            if(juego.generos().contains(genero)){
                listaFiltrada.add(juego);
            }
        }
        return listaFiltrada;
    }

    public List<Juego> calcularPaginacion(List<Juego> juegos, int numPagina, int tamanioPagina){
        List<Juego> paginacionCalculada = new ArrayList<>();
        if (numPagina > -1 && tamanioPagina > 0) {
            paginacionCalculada = juegos.stream().skip((long) numPagina * tamanioPagina).limit(tamanioPagina).toList();
        }
        return  paginacionCalculada;
    }
}
