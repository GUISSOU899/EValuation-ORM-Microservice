package ma.projet.service;

import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.dao.DaoImpl;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class ProjetService extends DaoImpl<Projet> {
    public ProjetService() { super(Projet.class); }

    /** Tâches planifiées d’un projet (les dates dans Tache) */
    public List<Tache> findTachesPlanifieesDuProjet(int projetId) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                            "from Tache t where t.projet.id = :pid order by t.dateDebut", Tache.class)
                    .setParameter("pid", projetId)
                    .list();
        }
    }

    /** Tâches réalisées d’un projet + dates réelles (depuis EmployeTache) */
    public List<Object[]> findTachesRealiseesAvecDates(int projetId) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                            "select t, et.dateDebutReelle, et.dateFinReelle " +
                                    "from EmployeTache et join et.tache t " +
                                    "where t.projet.id = :pid and et.dateDebutReelle is not null " +
                                    "order by et.dateDebutReelle", Object[].class)
                    .setParameter("pid", projetId)
                    .list();
        }
    }
}
