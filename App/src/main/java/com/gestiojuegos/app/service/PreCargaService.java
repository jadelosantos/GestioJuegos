package com.gestiojuegos.app.service;

import com.gestiojuegos.app.model.Juego;
import com.gestiojuegos.app.model.JuegoCurado;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
public class PreCargaService {
    private final ListaJuegosService listaJuegosService;
    private final JuegoService juegoService;
    private final boolean precargaActiva;

    public PreCargaService(ListaJuegosService listaJuegosService, JuegoService juegoService,@Value("${catalogo.precarga:true}") boolean precargaActiva) {
        this.listaJuegosService = listaJuegosService;
        this.juegoService = juegoService;
        this.precargaActiva = precargaActiva;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void iniciarPrecarga() {
        if(!precargaActiva){
            log.info("Precarga desactivada (catalogo.precarga=false)");
            return;
        }
        log.info("Iniciando precarga...");
        Thread hiloFondo = new Thread(() -> precargar());
        hiloFondo.setName("precarga-catalogo");
        hiloFondo.setDaemon(true);
        hiloFondo.start();
    }

    private void precargar() {
        long inicio = System.currentTimeMillis();
        int cargados = 0;
        int vacios = 0;
        int dudosos = 0;


        for (JuegoCurado curado : listaJuegosService.getJuegos()) {
            try {
                Optional<Juego> juegoSteam = juegoService.obtenerJuego(curado.appid());
                String nombreCurado = normalizar(curado.nombre());
                if (juegoSteam.isEmpty()) {
                    vacios++;
                    log.warn("Juego vacio: {} , {}", curado.appid(), curado.nombre());
                } else {
                    String nombreSteam = normalizar(juegoSteam.get().nombre());
                    if (!nombreSteam.contains(nombreCurado) && !nombreCurado.contains(nombreSteam)) {
                        dudosos++;
                        cargados++;
                        log.warn("Nombre distinto: {} , {}", curado.nombre(), nombreSteam);
                    } else {
                        cargados++;
                    }
                }
            } catch (RuntimeException e) {
                log.error("Error a la hora de cargar el juego: {} ", curado.appid() + " " +  e.getLocalizedMessage());
            }

            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
        }
            log.info("Cargados (incluye dudosos): {} , Dudosos: {}, Vacios: {} , TE: {} ", cargados, dudosos, vacios, (System.currentTimeMillis() - inicio) / 1000);
    }

    private String normalizar(String texto){
        return texto.toLowerCase().replaceAll("[^\\p{L}\\p{N}]", "");
    }
}
