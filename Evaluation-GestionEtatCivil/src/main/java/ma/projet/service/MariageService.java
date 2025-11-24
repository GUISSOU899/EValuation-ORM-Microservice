package ma.projet.service;

import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.dao.DaoImpl;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.criteria.JpaCriteriaQuery;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Root;
import java.util.Date;
import java.util.List;

public class MariageService extends DaoImpl<Mariage> {
    public MariageService() { super(Mariage.class); }

    /** Hommes mariés à 4 femmes entre deux dates (Criteria API) */
    public List<Homme> findHommesAvec4FemmesEntreDates(Date d1, Date d2) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            CriteriaBuilder cb = s.getCriteriaBuilder();
            JpaCriteriaQuery<Homme> q = (JpaCriteriaQuery<Homme>) cb.createQuery(Homme.class);
            Root<Mariage> root = q.from(Mariage.class);
            q.select(root.get("homme"))
                    .where(cb.between(root.get("dateDebut"), d1, d2))
                    .groupBy(root.get("homme"))
                    .having(cb.ge(cb.count(root.get("femme")), 4L));
            return s.createQuery(q).list();
        }
    }

    /** Mariages d’un homme donné avec détails */
    public List<Mariage> getMariagesParHomme(int hommeId) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                            "from Mariage m where m.homme.id = :hid order by m.dateDebut", Mariage.class)
                    .setParameter("hid", hommeId)
                    .list();
        }
    }
}
