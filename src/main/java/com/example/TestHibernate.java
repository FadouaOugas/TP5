package com.example;

import org.hibernate.SessionFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.orm.hibernate5.HibernateTransactionManager;
import util.HibernateConfig;

public class TestHibernate {
    public static void main(String[] args) {
        System.out.println("=== Test de la configuration Hibernate ===");
        
        ApplicationContext context = new AnnotationConfigApplicationContext(HibernateConfig.class);

        // Test de la SessionFactory
        SessionFactory sessionFactory = context.getBean(SessionFactory.class);
        if (sessionFactory != null) {
            System.out.println("OK - SessionFactory est configuree correctement.");
        } else {
            System.out.println("ERREUR - SessionFactory non trouvee.");
        }

        // Test du TransactionManager
        HibernateTransactionManager txManager = context.getBean(HibernateTransactionManager.class);
        if (txManager != null) {
            System.out.println("OK - Transaction Manager est configure correctement.");
        } else {
            System.out.println("ERREUR - Transaction Manager non trouve.");
        }
        
        // Test de la DataSource
        try {
            javax.sql.DataSource dataSource = context.getBean(javax.sql.DataSource.class);
            if (dataSource != null) {
                System.out.println("OK - DataSource est configuree correctement.");
            } else {
                System.out.println("ERREUR - DataSource non trouvee.");
            }
        } catch (Exception e) {
            System.out.println("ERREUR - Erreur lors de la recuperation de la DataSource: " + e.getMessage());
        }
        
        System.out.println("\n=== Fin du test de configuration ===");
    }
}
