/**
 * Application principale du service GraphQL bancaire avec Spring Boot.
 * Point d'entrée de l'API GraphQL pour la gestion des comptes.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 * @since 2024
 */
package org.example.banqueservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Classe principale de l'application Spring Boot GraphQL.
 * Configure automatiquement tous les composants du service.
 * 
 * @author Ilyas MICHICH
 */
@SpringBootApplication
public class BanqueServiceApplication {

    /**
     * Méthode principale de démarrage de l'application.
     * Initialise le contexte Spring et le serveur GraphQL.
     * 
     * @param args Arguments de ligne de commande
     */
    public static void main(String[] args) {
        System.out.println("=== Service GraphQL Bancaire - Ilyas MICHICH ===");
        System.out.println("=== Démarrage de l'application... ===");
        SpringApplication.run(BanqueServiceApplication.class, args);
        System.out.println("=== API GraphQL prête à l'adresse /graphql ===");
    }

}
