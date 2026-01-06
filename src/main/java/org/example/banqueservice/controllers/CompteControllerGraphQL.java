/**
 * Contrôleur GraphQL pour la gestion des comptes bancaires.
 * Expose les requêtes et mutations GraphQL pour les opérations CRUD.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 * @since 2024
 */
package org.example.banqueservice.controllers;

import org.example.banqueservice.entites.Compte;
import lombok.AllArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import org.example.banqueservice.repositories.CompteRepository;

import java.util.List;
import java.util.Map;

/**
 * Contrôleur GraphQL pour les opérations sur les comptes bancaires.
 * Gère les requêtes et mutations définies dans le schéma GraphQL.
 * 
 * @author Ilyas MICHICH
 */
@Controller
@AllArgsConstructor
public class CompteControllerGraphQL {
    
    /** Repository pour l'accès aux données des comptes */
    private CompteRepository repositoireComptes;

    /**
     * Requête GraphQL pour récupérer tous les comptes.
     * 
     * @return Liste complète des comptes bancaires
     */
    @QueryMapping
    public List<Compte> allComptes() {
        System.out.println("[Ilyas MICHICH] Requête GraphQL: Récupération de tous les comptes");
        return repositoireComptes.findAll();
    }

    /**
     * Requête GraphQL pour récupérer un compte par son identifiant.
     * 
     * @param id Identifiant du compte recherché
     * @return Le compte trouvé
     * @throws RuntimeException si le compte n'existe pas
     */
    @QueryMapping
    public Compte compteById(@Argument Long id) {
        System.out.println("[Ilyas MICHICH] Requête GraphQL: Recherche du compte N° " + id);
        Compte compteTrouve = repositoireComptes.findById(id).orElse(null);
        if (compteTrouve == null) {
            throw new RuntimeException(String.format("[Ilyas MICHICH] Compte bancaire N°%s introuvable", id));
        }
        return compteTrouve;
    }

    /**
     * Mutation GraphQL pour créer ou modifier un compte.
     * 
     * @param compte Données du compte à enregistrer
     * @return Le compte enregistré avec son identifiant
     */
    @MutationMapping
    public Compte saveCompte(@Argument Compte compte) {
        System.out.println("[Ilyas MICHICH] Mutation GraphQL: Enregistrement d'un compte bancaire");
        return repositoireComptes.save(compte);
    }

    /**
     * Requête GraphQL pour obtenir les statistiques des soldes.
     * Calcule le nombre total, la somme et la moyenne des soldes.
     * 
     * @return Map contenant les statistiques (count, sum, average)
     */
    @QueryMapping
    public Map<String, Object> totalSolde() {
        System.out.println("[Ilyas MICHICH] Requête GraphQL: Calcul des statistiques de solde");
        long nombreComptes = repositoireComptes.count();
        double sommeSoldes = repositoireComptes.sumSoldes();
        double moyenneSoldes = nombreComptes > 0 ? sommeSoldes / nombreComptes : 0;

        return Map.of(
                "count", nombreComptes,
                "sum", sommeSoldes,
                "average", moyenneSoldes
        );
    }
}
