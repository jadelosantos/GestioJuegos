package com.gestiojuegos.app.model;
import java.util.List;

public record Lista(String id,
                    String nombre,
                    String descripcion,
                    boolean predeterminada,
                    List<Integer> gameIds) {
}
