package com.gestiojuegos.app.controller;

import com.gestiojuegos.app.model.SolicitudSesion;
import com.gestiojuegos.app.service.UsuarioService;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseToken;
import jakarta.servlet.http.HttpSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class AuthController{
    public static final String ATRIBUTO_UID = "uid";
    public static final String ATRIBUTO_EMAIL = "email";
    private final UsuarioService usuarioService;

    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/auth/sesion")
    public ResponseEntity<Void> sesion(HttpSession sesion,@RequestBody SolicitudSesion solicitud){
        try {
        if(solicitud.idToken() == null || solicitud.idToken().isBlank()) {
             return ResponseEntity.badRequest().build();
        }
        FirebaseToken token = FirebaseAuth.getInstance().verifyIdToken(solicitud.idToken());
        String uid = token.getUid();
       String email = token.getEmail();
       usuarioService.asegurarUsuario(uid,email);
       sesion.setAttribute(ATRIBUTO_UID,uid);
       sesion.setAttribute(ATRIBUTO_EMAIL,email);
       return ResponseEntity.ok().build();
        } catch (FirebaseAuthException e) {
            log.warn("Token de Firebase rechazado");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    @PostMapping("/auth/logout")
    public ResponseEntity<Void> cerrarSesion(HttpSession sesion){
        sesion.invalidate();
        return ResponseEntity.ok().build();
    }
}
