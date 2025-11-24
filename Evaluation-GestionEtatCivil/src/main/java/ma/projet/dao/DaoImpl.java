package ma.projet.dao;

import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class DaoImpl<T> implements IDao<T> {

    private final Class<T> entityClass;

    public DaoImpl(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    /** 🔹 Création (insertion) d’un objet dans la base */
    @Override
    public void create(T o) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            System.out.println("Tentative d'insertion de : " + o);

            // ✅ compatible Hibernate 6 + héritage JOINED
            session.save(o);

            tx.commit();
            System.out.println("✅ Insertion réussie pour : " + o);

        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                try {
                    tx.rollback();
                    System.err.println("⚠️ Transaction annulée (rollback) pour : " + o);
                } catch (Exception rbEx) {
                    System.err.println("Erreur pendant le rollback : " + rbEx.getMessage());
                }
            }
            System.err.println("❌ Erreur lors de create(" + entityClass.getSimpleName() + ") : " + e.getMessage());
            if (e.getCause() != null)
                System.err.println("➡️ Cause SQL : " + e.getCause().getMessage());
            e.printStackTrace();
        }
    }

    /** 🔹 Mise à jour */
    @Override
    public void update(T o) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.merge(o);
            tx.commit();
            System.out.println("✅ Mise à jour réussie pour : " + o);
        } catch (Exception e) {
            if (tx != null && tx.isActive()) tx.rollback();
            System.err.println("❌ Erreur update() : " + e.getMessage());
            if (e.getCause() != null)
                System.err.println("➡️ Cause SQL : " + e.getCause().getMessage());
        }
    }

    /** 🔹 Suppression */
    @Override
    public void delete(T o) {
        Transaction tx = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();
            session.remove(o);
            tx.commit();
            System.out.println("🗑️ Suppression réussie pour : " + o);
        } catch (Exception e) {
            if (tx != null && tx.isActive()) tx.rollback();
            System.err.println("❌ Erreur delete() : " + e.getMessage());
            if (e.getCause() != null)
                System.err.println("➡️ Cause SQL : " + e.getCause().getMessage());
        }
    }

    /** 🔹 Recherche par ID */
    @Override
    public T findById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            T result = session.get(entityClass, id);
            System.out.println("🔍 Requête findById(" + id + ") → " + result);
            return result;
        } catch (Exception e) {
            System.err.println("❌ Erreur findById() : " + e.getMessage());
            if (e.getCause() != null)
                System.err.println("➡️ Cause SQL : " + e.getCause().getMessage());
            return null;
        }
    }

    /** 🔹 Récupération de toutes les entités */
    @Override
    public List<T> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            List<T> results = session.createQuery("FROM " + entityClass.getSimpleName(), entityClass).list();
            System.out.println("📋 " + results.size() + " élément(s) trouvés dans " + entityClass.getSimpleName());
            return results;
        } catch (Exception e) {
            System.err.println("❌ Erreur findAll() : " + e.getMessage());
            if (e.getCause() != null)
                System.err.println("➡️ Cause SQL : " + e.getCause().getMessage());
            return null;
        }
    }
}
