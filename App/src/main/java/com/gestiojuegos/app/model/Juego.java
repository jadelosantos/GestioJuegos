package com.gestiojuegos.app.model;

import com.gestiojuegos.app.model.steam.Captura;
import com.gestiojuegos.app.model.steam.Plataformas;

import java.util.List;

public record Juego(int appid,
                    String nombre,
                    String descripcion,
                    String edadRequerida,
                    boolean gratuito,
                    String precio,
                    String soporteMando,
                    List<String> publishers,
                    Plataformas plataformas,
                    Integer metacritic,
                    String metacriticUrl,
                    String fechaLanzamiento,
                    boolean proximamente,
                    List<String> generos,
                    List<Captura> capturas,
                    String portadaUrl,
                    String heroUrl) {
}
