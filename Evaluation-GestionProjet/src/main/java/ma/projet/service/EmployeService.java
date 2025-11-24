package ma.projet.service;

import ma.projet.classes.Employe;
import ma.projet.classes.Projet;
import ma.projet.classes.Tache;
import ma.projet.dao.DaoImpl;
import ma.projet.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class EmployeService extends DaoImpl<Employe> {
    public EmployeService() { super(Employe.class); }

    /** Liste des tâches réalisées par un employé (date fin réelle non nulle) */
    public List<Tache> findTachesRealiseesParEmploye(int employeId) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                            "select et.tache " +
                                    "from EmployeTache et " +
                                    "where et.employe.id = :eid and et.dateFinReelle is not null " +
                                    "order by et.dateDebutReelle", Tache.class)
                    .setParameter("eid", employeId)
                    .list();
        }
    }

    /** Liste des projets gérés (chef) par un employé */
    public List<Projet> findProjetsGeresParEmploye(int employeId) {
        try (Session s = HibernateUtil.getSessionFactory().openSession()) {
            return s.createQuery(
                            "from Projet p where p.chef.id = :eid order by p.dateDebut", Projet.class)
                    .setParameter("eid", employeId)
                    .list();
        }
    }
}
