package com.example;

import dao.IDao;
import entities.Product;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import util.HibernateConfig;

public class Presentation2 {
    public static void main(String[] args) {
        System.out.println("=== Test du DAO Product ===");
        
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        // Récupération du DAO via l'injection de dépendances
        IDao<Product> productDao = context.getBean("productDaoImpl", IDao.class);

        try {
            // Création d'un produit
            Product product = new Product();
            product.setName("Produit Test");
            product.setPrice(100.0);

            // Sauvegarde du produit
            boolean created = productDao.create(product);
            
            if (created) {
                System.out.println("OK - Produit sauvegarde avec succes : " + product.getName());
                System.out.println("   - ID: " + product.getId());
                System.out.println("   - Prix: " + product.getPrice() + " euros");
            } else {
                System.out.println("ERREUR - Erreur lors de la sauvegarde du produit");
            }
            
            // Test de récupération
            System.out.println("\n--- Test de récupération ---");
            Product retrievedProduct = productDao.findById(product.getId());
            if (retrievedProduct != null) {
                System.out.println("OK - Produit recupere : " + retrievedProduct.getName());
            } else {
                System.out.println("ERREUR - Produit non trouve");
            }
            
        } catch (Exception e) {
            System.err.println("ERREUR - Erreur lors de l'execution: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Fermeture du contexte Spring
            if (context instanceof org.springframework.context.support.AbstractApplicationContext) {
                ((org.springframework.context.support.AbstractApplicationContext) context).close();
            }
        }
        
        System.out.println("\n=== Fin du test DAO ===");
    }
}
