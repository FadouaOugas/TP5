package com.example;

import dao.IDao;
import entities.Product;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

/**
 * Classe principale pour démontrer l'utilisation de Spring-Hibernate
 * Teste toutes les opérations CRUD sur l'entité Product
 * 
 * @author Votre Nom
 * @version 1.0
 */
public class Main {
    
    public static void main(String[] args) {
        System.out.println("=== Démonstration Spring-Hibernate ===");
        
        // Initialisation du contexte Spring
        AnnotationConfigApplicationContext context = 
            new AnnotationConfigApplicationContext(HibernateConfig.class);
        
        // Récupération du DAO via l'injection de dépendances
        IDao<Product> productDao = context.getBean("productDaoImpl", IDao.class);
        
        try {
            // Test des opérations CRUD
            System.out.println("\n1. Création de produits...");
            
            Product product1 = new Product("Laptop", 999.99);
            boolean created1 = productDao.create(product1);
            if (created1) {
                System.out.println("✓ Produit créé: " + product1.getName() + " - " + product1.getPrice() + "€");
            }
            
            Product product2 = new Product("Smartphone", 599.99);
            boolean created2 = productDao.create(product2);
            if (created2) {
                System.out.println("✓ Produit créé: " + product2.getName() + " - " + product2.getPrice() + "€");
            }
            
            System.out.println("\n2. Recherche par ID...");
            Product foundProduct = productDao.findById(1);
            if (foundProduct != null) {
                System.out.println("✓ Produit trouvé: " + foundProduct.getName() + " - " + foundProduct.getPrice() + "€");
            } else {
                System.out.println("✗ Aucun produit trouvé avec l'ID 1");
            }
            
            System.out.println("\n3. Mise à jour d'un produit...");
            if (foundProduct != null) {
                foundProduct.setPrice(899.99);
                boolean updated = productDao.update(foundProduct);
                if (updated) {
                    System.out.println("✓ Prix mis à jour: " + foundProduct.getName() + " - " + foundProduct.getPrice() + "€");
                }
            }
            
            System.out.println("\n4. Liste de tous les produits...");
            var allProducts = productDao.findAll();
            if (allProducts != null && !allProducts.isEmpty()) {
                System.out.println("✓ Nombre de produits: " + allProducts.size());
                for (Product p : allProducts) {
                    System.out.println("  - " + p.getName() + " - " + p.getPrice() + "€");
                }
            } else {
                System.out.println("✗ Aucun produit trouvé");
            }
            
            System.out.println("\n5. Suppression d'un produit...");
            if (product2 != null) {
                boolean deleted = productDao.delete(product2);
                if (deleted) {
                    System.out.println("✓ Produit supprimé: " + product2.getName());
                }
            }
            
            System.out.println("\n6. Liste finale des produits...");
            allProducts = productDao.findAll();
            if (allProducts != null && !allProducts.isEmpty()) {
                System.out.println("✓ Nombre de produits restants: " + allProducts.size());
                for (Product p : allProducts) {
                    System.out.println("  - " + p.getName() + " - " + p.getPrice() + "€");
                }
            } else {
                System.out.println("✗ Aucun produit restant");
            }
            
        } catch (Exception e) {
            System.err.println("✗ Erreur lors de l'exécution: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Fermeture du contexte Spring
            if (context instanceof org.springframework.context.support.AbstractApplicationContext) {
                ((org.springframework.context.support.AbstractApplicationContext) context).close();
            }
        }
        
        System.out.println("\n=== Fin de la démonstration ===");
    }
}
