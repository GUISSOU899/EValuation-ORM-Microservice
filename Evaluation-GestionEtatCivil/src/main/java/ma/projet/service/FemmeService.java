package ma.projet.service;

import ma.projet.beans.Femme;
import ma.projet.dao.DaoImpl;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import java.util.Date;
import java.util.List;

public class FemmeService extends DaoImpl<Femme> {
    public FemmeService() { super(Femme.class); }

    /** Nombre d’enfants d’une femme entre deux dates (requête native SQL) */
    public int getNbrEnfantsEntreDates(int femmeId, Date d1, Date d2) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            Object result = s.createNativeQuery(
                            "SELECT SUM(nbrEnfant) FROM mariage " +
                                    "WHERE femme_id = :fid AND dateDebut BETWEEN :d1 AND :d2")
                    .setParameter("fid", femmeId)
                    .setParameter("d1", d1)
                    .setParameter("d2", d2)
                    .getSingleResult();
            return result != null ? ((Number) result).intValue() : 0;
        }
    }

    /** Femmes mariées deux fois ou plus (requête nommée) */
    public List<Femme> getFemmesMarieesDeuxFois() {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createNamedQuery("Femme.mariedDeuxFois", Femme.class).list();
        }
    }
}
