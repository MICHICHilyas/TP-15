/**
 * Interface de repository pour l'accès aux comptes bancaires.
 * Utilise Spring Data JPA avec requêtes personnalisées.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 * @since 2024
 */
package org.example.banqueservice.repositories;

import org.example.banqueservice.entites.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

/**
 * Repository JPA pour les opérations sur les comptes bancaires.
 * Inclut une requête personnalisée pour le calcul des statistiques.
 * 
 * @author Ilyas MICHICH
 */
public interface CompteRepository extends JpaRepository<Compte, Long> {

    /**
     * Calcule la somme totale des soldes de tous les comptes.
     * Utilise COALESCE pour retourner 0 si aucun compte n'existe.
     * 
     * @return Somme des soldes ou 0 si table vide
     */
    @Query("SELECT COALESCE(SUM(c.solde), 0) FROM Compte c")
    double sumSoldes();
}
