package dao;

import java.util.List;

/**
 * Interface générique pour les opérations CRUD (Create, Read, Update, Delete)
 * Définit les méthodes communes à toutes les entités
 * 
 * @param <T> le type d'entité à gérer
 * @author Votre Nom
 * @version 1.0
 */
public interface IDao<T> {
    
    /**
     * Crée une nouvelle entité dans la base de données
     * @param o l'entité à créer
     * @return true si la création a réussi, false sinon
     */
    boolean create(T o);
    
    /**
     * Supprime une entité de la base de données
     * @param o l'entité à supprimer
     * @return true si la suppression a réussi, false sinon
     */
    boolean delete(T o);
    
    /**
     * Met à jour une entité existante dans la base de données
     * @param o l'entité à mettre à jour
     * @return true si la mise à jour a réussi, false sinon
     */
    boolean update(T o);
    
    /**
     * Recherche une entité par son identifiant
     * @param id l'identifiant de l'entité
     * @return l'entité trouvée ou null si non trouvée
     */
    T findById(int id);
    
    /**
     * Récupère toutes les entités de la base de données
     * @return une liste contenant toutes les entités
     */
    List<T> findAll();
}