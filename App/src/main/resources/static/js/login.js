import { auth } from "./firebase.js";
import {
    createUserWithEmailAndPassword,
    signInWithEmailAndPassword
} from "https://www.gstatic.com/firebasejs/13.5.0/firebase-auth.js";

const formularioLogin = document.getElementById("formulario-login");
const mensaje = document.getElementById("mensaje");
const campoEmail = document.getElementById("email-login");
const campoPassword = document.getElementById("password-login");

formularioLogin.addEventListener("submit", (evento) =>{
    evento.preventDefault();
});

