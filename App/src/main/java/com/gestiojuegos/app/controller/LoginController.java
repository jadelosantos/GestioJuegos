package com.gestiojuegos.app.controller;

import com.google.rpc.context.AttributeContext;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
        @GetMapping("/login")
        public String login(HttpSession sesion){
            if(sesion.getAttribute(AuthController.ATRIBUTO_UID) != null){
                return "redirect:/";
            }
            return "login";
        }
}
