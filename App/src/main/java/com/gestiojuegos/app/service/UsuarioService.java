package com.gestiojuegos.app.service;

import com.google.cloud.firestore.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ExecutionException;

@Slf4j
@Service
public class UsuarioService {
    private final Firestore firestore;

    public UsuarioService(Firestore firestore) {
        this.firestore = firestore;
    }

    public void asegurarUsuario(String uid, String email) {
        try {
            DocumentReference referenciaUsuario = firestore.collection("users").document(uid);
            DocumentReference referenciaLista = referenciaUsuario.collection("lists").document("deseados");
            DocumentSnapshot instantanea = referenciaUsuario.get().get();
            if (instantanea.exists()) {
                log.info("El usuario {} Existe",uid);
                return;
            }
            HashMap<String,Object> usuario = new HashMap<>();
            HashMap<String,Object> lista = new HashMap<>();
            usuario.put("email",email);
            usuario.put("createdAt",FieldValue.serverTimestamp());
            usuario.put("isGuest",false);
            lista.put("name","Lista de deseados");
            lista.put("description","juegos deseados del usuario");
            lista.put("createdAt",FieldValue.serverTimestamp());
            lista.put("updatedAt",FieldValue.serverTimestamp());
            lista.put("gameIds", List.of());
            lista.put("predeterminada",true);
            WriteBatch escritura = firestore.batch();
            escritura.set(referenciaUsuario,usuario);
            escritura.set(referenciaLista,lista);
            escritura.commit().get();
            log.info("El usuario {} esta asegurado",uid);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("Se interrumpió la comprobación del usuario {}", uid);
            throw new IllegalStateException("No se pudo comprobar el usuario " + uid, e);
        } catch (ExecutionException e) {
            log.error("Firestore falló con el usuario {}: {}", uid, e.getMessage());
            throw new IllegalStateException("No se pudo guardar el usuario " + uid, e);
        }
    }
}
