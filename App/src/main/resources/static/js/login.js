import { auth } from "./firebase.js";
import {
    createUserWithEmailAndPassword,
    signInWithEmailAndPassword
} from "https://www.gstatic.com/firebasejs/13.5.0/firebase-auth.js";

    const formularioLogin = document.getElementById("formulario-login");
    const formularioRegistro = document.getElementById("formulario-registro");
    const mensaje = document.getElementById("mensaje");
    const campoEmail = document.getElementById("email-login");
    const campoPassword = document.getElementById("password-login");
    const campoEmailRegistro = document.getElementById("email-registro");
    const campoPasswordRegistro = document.getElementById("password-registro");

    formularioLogin.addEventListener("submit", async (evento) =>{
        evento.preventDefault();
        mensaje.textContent = "";
        evento.submitter.disabled = true;
        try{
            const credencial = await signInWithEmailAndPassword(auth,campoEmail.value,campoPassword.value);
            await crearSesionEnServidor(credencial.user);
        }catch (error){
            console.error(error);
            mensaje.textContent = textoDeError(error);
        }finally {
            evento.submitter.disabled = false;
        }
    });

    formularioRegistro.addEventListener("submit", async (evento) =>{
        evento.preventDefault();
        mensaje.textContent = "";
        evento.submitter.disabled = true;
        try{
            const credencial = await createUserWithEmailAndPassword(auth,campoEmailRegistro.value,campoPasswordRegistro.value);
            await crearSesionEnServidor(credencial.user);
        }catch (error){
            console.error(error);
            mensaje.textContent = textoDeError(error);
        }finally {
            evento.submitter.disabled = false;
        }
    });



    async function crearSesionEnServidor(user){
        const token = await user.getIdToken();
        const respuesta = await fetch("/auth/sesion",{
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ idToken: token })
        });
        if(!respuesta.ok){
            throw new Error("sesion-servidor");
        }
        window.location.href = "/";
    }

    function textoDeError(error){
        let textoError = "";
            if(error.message === "sesion-servidor"){
                return "No se pudo iniciar la sesion en el servidor";
            }
            switch (error.code){
                case "auth/invalid-credential":
                    textoError = "Correo o contraseña incorrectos";
                   break;
                case "auth/email-already-in-use":
                    textoError = "Ese correo ya esta en uso";
                    break;
                case "auth/weak-password":
                    textoError = "Contraseña demasiado debil";
                    break;
                case "auth/invalid-email":
                    textoError = "El correo no es valido";
                    break;
                case "auth/too-many-requests":
                    textoError = "Demasiados intentos, espera un segundo y vuelve a intentarlo";
                    break;
                default:
                    textoError = "Algo ha fallado intentalo de nuevo";
            }
        return textoError;
    }







