package com.gestiojuegos.app.config;

import com.google.auth.oauth2.GoogleCredentials;
import com.google.cloud.firestore.Firestore;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseOptions;
import com.google.firebase.cloud.FirestoreClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

@Configuration
public class FirebaseConfig {
    private final FirebaseProperties serviceAccount;

    public FirebaseConfig(FirebaseProperties serviceAccount) {
        this.serviceAccount = serviceAccount;
    }

    @Bean
    public Firestore firestore() throws IOException {
        String ruta = serviceAccount.credentialsPath();
        try (FileInputStream archivo = new FileInputStream(ruta)) {
            GoogleCredentials credenciales = GoogleCredentials.fromStream(archivo);
            FirebaseOptions opciones = FirebaseOptions.builder().setCredentials(credenciales).build();
            FirebaseApp.initializeApp(opciones);
            if (FirebaseApp.getApps().isEmpty()) {
                FirebaseApp.initializeApp(opciones);
            }
            return FirestoreClient.getFirestore();
        }
    }
}
