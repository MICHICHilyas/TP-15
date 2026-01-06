/**
 * Gestionnaire d'exceptions personnalisé pour GraphQL.
 * Intercepte les erreurs et les formate en réponses GraphQL appropriées.
 * 
 * @author Ilyas MICHICH
 * @version 1.0
 * @since 2024
 */
package org.example.banqueservice.exception;

import graphql.ErrorClassification;
import graphql.GraphQLError;
import graphql.language.SourceLocation;
import graphql.schema.DataFetchingEnvironment;
import org.springframework.graphql.execution.DataFetcherExceptionResolverAdapter;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * Résolveur d'exceptions GraphQL personnalisé.
 * Transforme les exceptions Java en erreurs GraphQL formatées.
 * 
 * @author Ilyas MICHICH
 */
@Component
public class GraphQLExceptionHandler extends DataFetcherExceptionResolverAdapter {
    
    /**
     * Résout une exception en une erreur GraphQL unique.
     * 
     * @param exceptionCapturee L'exception à transformer
     * @param environnementExecution Contexte d'exécution GraphQL
     * @return Erreur GraphQL formatée avec le message approprié
     */
    @Override
    protected GraphQLError resolveToSingleError(Throwable exceptionCapturee, DataFetchingEnvironment environnementExecution) {
        System.out.println("[Ilyas MICHICH] Erreur GraphQL interceptée: " + exceptionCapturee.getMessage());
        
        return new GraphQLError() {
            @Override
            public String getMessage() {
                return "[Ilyas MICHICH] " + exceptionCapturee.getMessage();
            }

            @Override
            public List<SourceLocation> getLocations() {
                return null;
            }

            @Override
            public ErrorClassification getErrorType() {
                return null;
            }
        };
    }
}
