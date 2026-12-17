package com.gestiojuegos.app.service;

import com.gestiojuegos.app.model.Lista;
import com.google.cloud.firestore.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.ExecutionException;

@Slf4j
@Service
public class ListaService {
    private final Firestore firestore;

    public ListaService(Firestore firestore) {
        this.firestore = firestore;
    }

    /*public List<Lista> listarLista(String uid) {
        try {
            List<Lista> listas = List.of();
            CollectionReference referenciaLista = firestore.collection("users").document(uid).collection("lists");
            QuerySnapshot resultadoLista = referenciaLista.get().get();
            for(QueryDocumentSnapshot queryResult : resultadoLista){
                String id = queryResult.getId();
                String nombre = queryResult.getString("name");
                String descripcion = queryResult.getString("descripcion");
                boolean predeterminada = Boolean.TRUE.equals(queryResult.getBoolean("predeterminada"));
                List<Integer> gameIds = List.of();
                for(Long id : queryResult.get("gameIds")){

                }
                Lista lista = new Lista()
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Se interrumpió la comprobación la creacion de la lista {}", uid);
            throw new IllegalStateException("No se pudo crear la lista " + uid, e);
        } catch (ExecutionException e) {
            log.error("Firestore falló al crear la lista {}: {}", uid, e.getMessage());
            throw new IllegalStateException("No se pudo guardar la lista " + uid, e);
        }
        */
    }
