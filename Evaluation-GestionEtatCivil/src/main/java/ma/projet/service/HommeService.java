package ma.projet.service;

import ma.projet.beans.Homme;
import ma.projet.beans.Mariage;
import ma.projet.dao.DaoImpl;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;
import java.util.Date;
import java.util.List;

public class HommeService extends DaoImpl<Homme> {
    public HommeService() { super(Homme.class); }

    /** Liste des épouses d’un homme entre deux dates */
    public List<Mariage> findEpousesEntreDates(int hommeId, Date d1, Date d2) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                            "from Mariage m where m.homme.id = :hid and m.dateDebut between :d1 and :d2",
                            Mariage.class)
                    .setParameter("hid", hommeId)
                    .setParameter("d1", d1)
                    .setParameter("d2", d2)
                    .list();
        }
    }
}
