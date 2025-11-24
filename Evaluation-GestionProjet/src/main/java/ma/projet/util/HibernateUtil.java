package ma.projet.util;

import ma.projet.classes.*;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static final SessionFactory sessionFactory;

    static {
        try {
            // 🔹 Création de la configuration Hibernate
            Configuration cfg = new Configuration();
            cfg.configure("hibernate.cfg.xml"); // lit le fichier XML

            // 🔹 Enregistrement des classes annotées
            cfg.addAnnotatedClass(Employe.class);
            cfg.addAnnotatedClass(EmployeTache.class);
            cfg.addAnnotatedClass(Projet.class);
            cfg.addAnnotatedClass(Tache.class);

            // 🔹 Construction de la SessionFactory
            sessionFactory = cfg.buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("Échec de création de la SessionFactory : " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void shutdown() {
        getSessionFactory().close();
    }
}
