package ma.projet.util;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class HibernateUtil {

    private static SessionFactory sessionFactory;

    static {
        try {
            System.out.println("🟢 Chargement configuration Hibernate 6...");

            // 1️⃣ Charger le fichier hibernate.cfg.xml via le ServiceRegistry
            StandardServiceRegistry registry = new StandardServiceRegistryBuilder()
                    .configure("hibernate.cfg.xml")
                    .build();

            System.out.println("📂 hibernate.cfg.xml chargé avec succès.");

            // 2️⃣ Construire Metadata (Hibernate 6)
            Metadata metadata = new MetadataSources(registry).buildMetadata();

            // 3️⃣ Construire la SessionFactory
            sessionFactory = metadata.buildSessionFactory();

            System.out.println("✅ SessionFactory initialisée !");
            System.out.println("🧩 Entités détectées : " + metadata.getEntityBindings());

        } catch (Exception e) {
            System.err.println("❌ Erreur initialisation Hibernate : " + e.getMessage());
            e.printStackTrace();
            throw new ExceptionInInitializerError(e);
        }
    }

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }

    public static void shutdown() {
        if (sessionFactory != null) {
            sessionFactory.close();
            System.out.println("🔴 SessionFactory fermée.");
        }
    }
}
