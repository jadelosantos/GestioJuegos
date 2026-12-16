package com.gestiojuegos.app.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;

@ControllerAdvice
public class DatosSesionAdvice {

    @ModelAttribute("emailUsuario")
    public String devolverCorreo(HttpSession sesion){
        String correo = (String) sesion.getAttribute(AuthController.ATRIBUTO_EMAIL);
        return correo;
    }
}
