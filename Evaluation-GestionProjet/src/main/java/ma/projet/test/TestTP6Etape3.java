package ma.projet.test;

import ma.projet.classes.*;
import ma.projet.service.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/**
 * 🔹 TP6 – Étape 3
 * Programme de test global pour vérifier les méthodes de :
 * EmployeService, ProjetService et TacheService
 */
public class TestTP6Etape3 {

    public static void main(String[] args) throws Exception {

        // Format de date utilisé partout
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        // ==== Initialisation des services ====
        EmployeService employeService = new EmployeService();
        ProjetService projetService = new ProjetService();
        TacheService tacheService = new TacheService();
        EmployeTacheService etService = new EmployeTacheService();

        // ==== Données de base ====
        Employe chef = new Employe("Dupont", "Jean", "0600000000");
        employeService.create(chef);

        Projet projet = new Projet("Gestion de stock",
                sdf.parse("14/01/2013"),
                sdf.parse("30/04/2013"),
                chef);
        projetService.create(projet);

        // Tâches planifiées pour le projet
        Tache t1 = new Tache("Analyse", sdf.parse("10/02/2013"), sdf.parse("20/02/2013"), 1500, projet);
        Tache t2 = new Tache("Conception", sdf.parse("10/03/2013"), sdf.parse("15/03/2013"), 2000, projet);
        Tache t3 = new Tache("Développement", sdf.parse("10/04/2013"), sdf.parse("25/04/2013"), 2500, projet);

        tacheService.create(t1);
        tacheService.create(t2);
        tacheService.create(t3);

        // Assignation Employé ↔ Tâche
        etService.create(new EmployeTache(chef, t1, sdf.parse("10/02/2013"), sdf.parse("20/02/2013")));
        etService.create(new EmployeTache(chef, t2, sdf.parse("10/03/2013"), sdf.parse("15/03/2013")));
        etService.create(new EmployeTache(chef, t3, sdf.parse("10/04/2013"), sdf.parse("25/04/2013")));

        System.out.println("====================================================");
        System.out.println("  🔹 TESTS DU TP6 – ÉTAPE 3 🔹 ");
        System.out.println("====================================================\n");

        // ===== 1️⃣ Tâches réalisées par un employé =====
        System.out.println("Tâches réalisées par l’employé " + chef.getNom() + " :");
        List<Tache> tachesEmp = employeService.findTachesRealiseesParEmploye(chef.getId());
        tachesEmp.forEach(t -> System.out.println(" - " + t.getNom()));
        System.out.println("----------------------------------------------------\n");

        // ===== 2️⃣ Projets gérés par un employé =====
        System.out.println("Projets gérés par l’employé " + chef.getNom() + " :");
        List<Projet> projetsEmp = employeService.findProjetsGeresParEmploye(chef.getId());
        projetsEmp.forEach(p -> System.out.println(" - " + p.getNom()));
        System.out.println("----------------------------------------------------\n");

        // ===== 3️⃣ Tâches planifiées pour un projet =====
        System.out.println("Tâches planifiées du projet : " + projet.getNom());
        List<Tache> planifiees = projetService.findTachesPlanifieesDuProjet(projet.getId());
        planifiees.forEach(t -> System.out.printf(" - %s (%s → %s)%n",
                t.getNom(), sdf.format(t.getDateDebut()), sdf.format(t.getDateFin())));
        System.out.println("----------------------------------------------------\n");

        // ===== 4️⃣ Tâches réalisées avec les dates réelles =====
        System.out.println("Tâches réalisées avec dates réelles :");
        List<Object[]> realisees = projetService.findTachesRealiseesAvecDates(projet.getId());
        System.out.printf("%-5s %-15s %-15s %-15s%n", "Num", "Nom", "Début Réelle", "Fin Réelle");
        for (Object[] row : realisees) {
            Tache t = (Tache) row[0];
            Date debutR = (Date) row[1];
            Date finR = (Date) row[2];
            System.out.printf("%-5d %-15s %-15s %-15s%n",
                    t.getId(),
                    t.getNom(),
                    debutR != null ? sdf.format(debutR) : "-",
                    finR != null ? sdf.format(finR) : "-");
        }
        System.out.println("----------------------------------------------------\n");

        // ===== 5️⃣ Tâches dont le prix > 1000 DH =====
        System.out.println("Tâches dont le prix > 1000 DH :");
        List<Tache> chères = tacheService.findPrixSuperieurA(1000);
        chères.forEach(t -> System.out.printf(" - %s (%.2f DH)%n", t.getNom(), t.getPrix()));
        System.out.println("----------------------------------------------------\n");

        // ===== 6️⃣ Tâches réalisées entre deux dates =====
        System.out.println("Tâches réalisées entre 01/03/2013 et 30/04/2013 :");
        List<Tache> entreDates = tacheService.findRealiseesEntre(
                sdf.parse("01/03/2013"), sdf.parse("30/04/2013"));
        entreDates.forEach(t -> System.out.println(" - " + t.getNom()));
        System.out.println("----------------------------------------------------\n");

        System.out.println("✅ Tous les tests se sont terminés avec succès !");
    }
}
