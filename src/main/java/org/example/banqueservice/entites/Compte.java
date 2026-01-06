/**
 * Entité JPA représentant un compte bancaire.
 * Mappée sur la table 'compte' pour le stockage persistant.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 * @since 2024
 */
package org.example.banqueservice.entites;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

/**
 * Entité représentant un compte bancaire dans le système GraphQL.
 * Contient les attributs essentiels pour la gestion bancaire.
 * 
 * @author Ilyas MICHICH
 */
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Compte {
    
    /** Identifiant unique auto-généré du compte */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /** Solde actuel du compte en dirhams */
    private double solde;

    /** Date d'ouverture/création du compte */
    @Temporal(TemporalType.DATE)
    private Date dateCreation;

    /** Catégorie du compte (COURANT ou EPARGNE) */
    @Enumerated(EnumType.STRING)
    private TypeCompte type;
}
