import { auth } from "./firebase.js";
import { signOut } from "https://www.gstatic.com/firebasejs/13.5.0/firebase-auth.js";

const botonSalir = document.getElementById("boton-salir");

if (botonSalir) {
    botonSalir.addEventListener("click", async () => {
        try {
            // 1. El servidor olvida la sesión
            await fetch("/auth/logout", { method: "POST" });
            // 2. Firebase olvida la sesión del navegador
            await signOut(auth);
        } catch (error) {
            console.error(error);
        } finally {
            window.location.href = "/login";
        }
    });
}