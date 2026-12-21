package com.gestiojuegos.app.service;

import com.gestiojuegos.app.model.Lista;
import com.google.cloud.firestore.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

@Slf4j
@Service
public class ListaService {
    private final Firestore firestore;

    public ListaService(Firestore firestore) {
        this.firestore = firestore;
    }

    public List<Lista> listarLista(String uid) {
        try {
            List<Lista> listas = new ArrayList<>();
            CollectionReference referenciaLista = firestore.collection("users").document(uid).collection("lists");
            QuerySnapshot resultadoLista = referenciaLista.get().get();
            for (QueryDocumentSnapshot queryResult : resultadoLista) {
                String id = queryResult.getId();
                String nombre = queryResult.getString("name");
                String descripcion = queryResult.getString("description");
                boolean predeterminada = Boolean.TRUE.equals(queryResult.getBoolean("predeterminada"));
                Object valor = queryResult.get("gameIds");
                List<Integer> gameIds = List.of();
                if (valor instanceof List<?> elementos) {
                    gameIds = elementos.stream()
                            .map(elemento -> ((Number) elemento).intValue())
                            .toList();
                }
                listas.add(new Lista(id, nombre, descripcion, predeterminada, gameIds));
            }
            return listas;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Se interrumpió el listado de las listas del usuario {}", uid);
            throw new IllegalStateException("No se pudo listar la lista " + uid, e);
        } catch (ExecutionException e) {
            log.error("Firestore falló al listar la lista {}: {}", uid, e.getMessage());
            throw new IllegalStateException("No se pudo guardar la lista " + uid, e);
        }


    }

    public void crearLista(String uid, String nombre, String descripcion) {
        try {
            if (nombre == null || nombre.isBlank()) {
                throw new IllegalArgumentException("El nombre no puede estar vacío");
            }

            String nombreLimpio = nombre.trim();
            if (nombreLimpio.length() > 50) {
                throw new IllegalArgumentException("Demasiados caracteres para el nombre");
            }

            String descripcionLimpia = descripcion == null ? "" : descripcion.trim();
            if (descripcionLimpia.length() > 200) {
                throw new IllegalArgumentException("Demasiados caracteres para la descripción");
            }
            if (listarLista(uid).stream().anyMatch(lista -> lista.nombre().equalsIgnoreCase(nombreLimpio))) {
                throw new IllegalArgumentException("Ya tienes una lista con ese nombre");
            }

            Map<String, Object> datos = new HashMap<>();

            datos.put("name", nombreLimpio);
            datos.put("description", descripcionLimpia);
            datos.put("createdAt", FieldValue.serverTimestamp());
            datos.put("updatedAt", FieldValue.serverTimestamp());
            datos.put("gameIds", List.of());
            datos.put("predeterminada", false);
            DocumentReference referenciaCreada = firestore.collection("users").document(uid).collection("lists").add(datos).get();
            log.info("Lista creada con id: {}", referenciaCreada.getId());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Firestore falló al crear la lista {}: {}", uid, e.getMessage());
            throw new IllegalStateException("No se pudo guardar la lista " + uid, e);
        }catch (ExecutionException e){
            throw new IllegalStateException("Hubo un error en la ejecucion a la hora de guardar la lista " + uid, e);
        }
    }

    public void borrarLista(String uid, String idLista){
        DocumentReference referencia = firestore.collection("users")
                .document(uid)
                .collection("lists")
                .document(idLista);
        try {
            DocumentSnapshot referenciaLista = referencia.get().get();
            if(referenciaLista.exists() && Boolean.FALSE.equals(referenciaLista.getBoolean("predeterminada"))){
                referencia.delete().get();
                log.info("Lista {} borrada por el usuario {}", idLista, uid);
            }else{
                throw new IllegalArgumentException("No se pudo borrar la lista por que no existe o es la lista predeterminada" + idLista);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Firestore falló al borrar la lista {}: {}", idLista, e.getMessage());
            throw new IllegalStateException("No se pudo borrar la lista " + idLista, e);
        } catch (ExecutionException e) {
            throw new IllegalStateException("Hubo un error en la ejecucion a la hora de borrar la lista " + idLista, e);
        }
    }

}

