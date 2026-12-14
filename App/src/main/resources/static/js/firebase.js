import {getAuth} from "https://www.gstatic.com/firebasejs/13.5.0/firebase-auth.js";
// Import the functions you need from the SDKs you need

import {initializeApp} from "https://www.gstatic.com/firebasejs/13.5.0/firebase-app.js";

// TODO: Add SDKs for Firebase products that you want to use

// https://firebase.google.com/docs/web/setup#available-libraries

// Your web app's Firebase configuration

const firebaseConfig = {

    apiKey: "AIzaSyCe_AbOgNQecNen_k8-142zXKp2r6uZVV0",

    authDomain: "gestiojuegos.firebaseapp.com",

    projectId: "gestiojuegos",

    storageBucket: "gestiojuegos.firebasestorage.app",

    messagingSenderId: "564117652527",

    appId: "1:564117652527:web:e34992c78712b06ee132da"

};

// Initialize Firebase
const app = initializeApp(firebaseConfig);
export const auth = getAuth(app);
