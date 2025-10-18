package metier;

import dao.IDao;
import entities.Product;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Implémentation du DAO pour l'entité Product
 * Utilise Hibernate pour les opérations de persistance
 * 
 * @author Votre Nom
 * @version 1.0
 */
@Repository
public class ProductDaoImpl implements IDao<Product> {

    @Autowired
    private SessionFactory sessionFactory;

    /**
     * Crée un nouveau produit dans la base de données
     * @param product le produit à créer
     * @return true si la création a réussi
     */
    @Override
    @Transactional
    public boolean create(Product product) {
        try {
            Session session = sessionFactory.getCurrentSession();
            session.save(product);
            return true;
        } catch (Exception e) {
            System.err.println("Erreur lors de la création du produit: " + e.getMessage());
            return false;
        }
    }

    /**
     * Supprime un produit de la base de données
     * @param product le produit à supprimer
     * @return true si la suppression a réussi
     */
    @Override
    @Transactional
    public boolean delete(Product product) {
        try {
            sessionFactory.getCurrentSession().delete(product);
            return true;
        } catch (Exception e) {
            System.err.println("Erreur lors de la suppression du produit: " + e.getMessage());
            return false;
        }
    }

    /**
     * Met à jour un produit existant dans la base de données
     * @param product le produit à mettre à jour
     * @return true si la mise à jour a réussi
     */
    @Override
    @Transactional
    public boolean update(Product product) {
        try {
            sessionFactory.getCurrentSession().update(product);
            return true;
        } catch (Exception e) {
            System.err.println("Erreur lors de la mise à jour du produit: " + e.getMessage());
            return false;
        }
    }

    /**
     * Recherche un produit par son identifiant
     * @param id l'identifiant du produit
     * @return le produit trouvé ou null si non trouvé
     */
    @Override
    @Transactional(readOnly = true)
    public Product findById(int id) {
        try {
            return sessionFactory.getCurrentSession().get(Product.class, id);
        } catch (Exception e) {
            System.err.println("Erreur lors de la recherche du produit: " + e.getMessage());
            return null;
        }
    }

    /**
     * Récupère tous les produits de la base de données
     * @return une liste contenant tous les produits
     */
    @Override
    @Transactional(readOnly = true)
    public List<Product> findAll() {
        try {
            return sessionFactory.getCurrentSession()
                    .createQuery("from Product", Product.class)
                    .list();
        } catch (Exception e) {
            System.err.println("Erreur lors de la récupération des produits: " + e.getMessage());
            return null;
        }
    }
}