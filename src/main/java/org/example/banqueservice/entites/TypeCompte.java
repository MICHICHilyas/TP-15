/**
 * Énumération des types de comptes bancaires.
 * Définit les catégories disponibles pour l'API GraphQL.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 * @since 2024
 */
package org.example.banqueservice.entites;

/**
 * Types de comptes bancaires supportés par le service GraphQL.
 * 
 * @author Ilyas MICHICH
 */
public enum TypeCompte {
    /** Compte courant pour transactions quotidiennes */
    COURANT,
    
    /** Compte épargne pour accumulation de fonds */
    EPARGNE
}
