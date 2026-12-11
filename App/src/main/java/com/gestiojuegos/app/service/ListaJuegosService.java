package com.gestiojuegos.app.service;


import com.gestiojuegos.app.model.JuegoCurado;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@Slf4j
@Service
public class ListaJuegosService {
    private List<JuegoCurado> juegos = List.of();
    private final ObjectMapper mapeador;
    public ListaJuegosService(ObjectMapper mapeador) {
        this.mapeador = mapeador;
    }

    @PostConstruct
    public void cargar(){
        ClassPathResource jsonJuegos = new ClassPathResource("juegos-desarrollo.json");
        try (InputStream leer = jsonJuegos.getInputStream()){
           juegos = mapeador.readValue(leer, new TypeReference<List<JuegoCurado>>(){});
            log.info("Juegos cargados: {}",juegos.size());
        }catch (IOException e){
            throw new IllegalStateException(
                    "No se pudo leer el archivo juegos-curados.json",
                    e
            );
        }
    }

    public List<JuegoCurado> getJuegos() {
        return juegos;
    }
}
