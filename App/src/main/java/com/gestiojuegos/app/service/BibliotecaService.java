package com.gestiojuegos.app.service;

import com.google.cloud.firestore.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;


@Slf4j
@Service
public class BibliotecaService {
    private final Firestore firestore;

    public BibliotecaService(Firestore firestore) {
        this.firestore = firestore;
    }

    public void marcarJugado(String uid, int appid) {
        if (appid <= 0) {
            log.error("El appid {} es invalido", appid);
            throw new IllegalArgumentException("El appid es invalido");
        }
        DocumentReference referencia = firestore.collection("users").document(uid).collection("library").document(String.valueOf(appid));
        Map<String, Object> jugado = new HashMap<>();
        jugado.put("played", true);
        jugado.put("playedAt", FieldValue.serverTimestamp());
        try {
            referencia.set(jugado).get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Firestore falló al intentar agregar el juego: {} como jugado {}", appid, e.getMessage());
            throw new IllegalStateException("No se pudo marcar el juego como jugado: " + appid + " " + e);
        } catch (ExecutionException e) {
            log.error("Firestore falló al intentar agregar el juego: {} como jugado {}", appid, e.getMessage());
            throw new IllegalStateException("Hubo un error en la ejecucion a la hora agregar el juego como jugado " + appid,e);
        }
    }

    public void desmarcarJugado(String uid, int appid) {
        if (appid <= 0) {
            log.error("El appid {} es invalido", appid);
            throw new IllegalArgumentException("El appid es invalido");
        }
        DocumentReference referencia = firestore.collection("users").document(uid).collection("library").document(String.valueOf(appid));
        try {
            referencia.delete().get();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Firestore falló al intentar desmarcar el juego: {} como jugado {}", appid, e.getMessage());
            throw new IllegalStateException("No se pudo desmarcar el juego: " + appid, e);
        } catch (ExecutionException e) {
            log.error("Firestore falló al intentar desmarcar el juego: {} como jugado {}", appid, e.getMessage());
            throw new IllegalStateException("Hubo un error en la ejecucion a la hora agregar el juego como no jugado " + appid , e);
        }
    }

    public Set<Integer> obtenerJugados(String uid) {
        try {
            QuerySnapshot resultado = firestore.collection("users")
                    .document(uid)
                    .collection("library")
                    .get()
                    .get();
            Set<Integer> appids = new HashSet<>();
            for (QueryDocumentSnapshot documento : resultado) {
                appids.add(Integer.parseInt(documento.getId()));
            }
            return appids;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Firestore falló al intentar conseguir los juegos jugados del usuario {} {}", uid, e.getMessage());
            throw new IllegalStateException("No se pudieron obtener los juegos jugados del usuario: " + uid, e);
        } catch (ExecutionException e) {
            log.error("Firestore falló al intentar conseguir los juegos jugados del usuario {} {}", uid, e.getMessage());
            throw new IllegalStateException("No se pudieron obtener los juegos jugados del usuario: " + uid, e);
        }
    }

    public boolean estadoJugado(String uid, int appid) {
        if (appid <= 0) {
            log.error("El appid {} es invalido", appid);
            throw new IllegalArgumentException("El appid es invalido");
        }
        DocumentReference referencia = firestore.collection("users").document(uid).collection("library").document(String.valueOf(appid));
        try {
            DocumentSnapshot snapshot = referencia.get().get();
            return snapshot.exists();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Firestore falló al intentar conseguir el estado del juego {} {}", appid, e.getMessage());
            throw new IllegalStateException("No se pudo obtener el estado jugado del juego: " + appid, e);
        } catch (ExecutionException e) {
            log.error("Firestore falló al intentar conseguir el estado del juego {} {}", appid, e.getMessage());
            throw new IllegalStateException("No se pudo obtener el estado jugado del juego: " + appid, e);
        }
    }

}
