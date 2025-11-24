package ma.projet.service;

import ma.projet.classes.Tache;
import ma.projet.dao.DaoImpl;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.util.Date;
import java.util.List;

public class TacheService extends DaoImpl<Tache> {
    public TacheService() { super(Tache.class); }

    /** Requête nommée (déclarée dans Tache.java) : prix > 1000 DH */
    public List<Tache> findPrixSuperieurA(double min) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createNamedQuery("Tache.byPrixSup", Tache.class)
                    .setParameter("min", min)
                    .list();
        }
    }

    /** Tâches réalisées entre 2 dates (sur la date FIN RÉELLE) */
    public List<Tache> findRealiseesEntre(Date d1, Date d2) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                            "select distinct t " +
                                    "from EmployeTache et join et.tache t " +
                                    "where et.dateFinReelle between :d1 and :d2 " +
                                    "order by et.dateFinReelle", Tache.class)
                    .setParameter("d1", d1)
                    .setParameter("d2", d2)
                    .list();
        }
    }
}
