package ma.projet.test;

import ma.projet.classes.*;
import ma.projet.service.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestTP6Etape2 {
    public static void main(String[] args) throws Exception {
        var sdf = new SimpleDateFormat("dd/MM/yyyy");

        EmployeService employeSrv = new EmployeService();
        ProjetService projetSrv = new ProjetService();
        TacheService tacheSrv = new TacheService();
        EmployeTacheService etSrv = new EmployeTacheService();

        // 🟢 1. Créer un employé (chef de projet)
        Employe chef = new Employe("Dupont", "Jean", "0600000000");
        employeSrv.create(chef);

        // 🟢 2. Créer un projet
        Projet projet = new Projet("Gestion de stock",
                sdf.parse("14/01/2013"),
                sdf.parse("30/04/2013"),
                chef);
        projetSrv.create(projet);

        // 🟢 3. Créer des tâches liées à ce projet
        Tache t1 = new Tache("Analyse", sdf.parse("10/02/2013"), sdf.parse("20/02/2013"), 1500, projet);
        Tache t2 = new Tache("Conception", sdf.parse("10/03/2013"), sdf.parse("15/03/2013"), 2000, projet);
        Tache t3 = new Tache("Développement", sdf.parse("10/04/2013"), sdf.parse("25/04/2013"), 2500, projet);

        tacheSrv.create(t1);
        tacheSrv.create(t2);
        tacheSrv.create(t3);

        // 🟢 4. Lier l’employé et les tâches avec des dates réelles
        etSrv.create(new EmployeTache(chef, t1, sdf.parse("10/02/2013"), sdf.parse("20/02/2013")));
        etSrv.create(new EmployeTache(chef, t2, sdf.parse("10/03/2013"), sdf.parse("15/03/2013")));
        etSrv.create(new EmployeTache(chef, t3, sdf.parse("10/04/2013"), sdf.parse("25/04/2013")));

        // 🟢 5. Récupérer et afficher le projet créé
        Projet p = projetSrv.getById(projet.getId());
        if (p != null) {
            System.out.printf("Projet : %d    Nom : %s    Date début : %s%n",
                    p.getId(), p.getNom(), sdf.format(p.getDateDebut()));

            System.out.println("Liste des tâches :");
            List<Object[]> realisees = projetSrv.findTachesRealiseesAvecDates(p.getId());
            System.out.printf("%-5s %-15s %-15s %-15s%n", "Num", "Nom", "Date Début Réelle", "Date Fin Réelle");
            for (Object[] row : realisees) {
                Tache t = (Tache) row[0];
                String debut = row[1] != null ? sdf.format((Date) row[1]) : "-";
                String fin = row[2] != null ? sdf.format((Date) row[2]) : "-";
                System.out.printf("%-5d %-15s %-15s %-15s%n", t.getId(), t.getNom(), debut, fin);
            }
        } else {
            System.out.println("⚠️ Aucun projet trouvé !");
        }
    }
}
