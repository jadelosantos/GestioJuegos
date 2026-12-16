import { auth } from "./firebase.js";
import { signOut } from "https://www.gstatic.com/firebasejs/13.5.0/firebase-auth.js";

const botonSalir = document.getElementById("boton-salir");

if (botonSalir) {
    botonSalir.addEventListener("click", async () => {
        try {
            await fetch("/auth/logout", { method: "POST" });
            await signOut(auth);
        } catch (error) {
            console.error(error);
        } finally {
            window.location.href = "/login";
        }
    });
}