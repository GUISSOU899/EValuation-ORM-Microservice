package ma.projet.test;

import ma.projet.beans.*;
import ma.projet.service.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestEtatCivil {

    public static void main(String[] args) throws Exception {

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        HommeService hommeService = new HommeService();
        FemmeService femmeService = new FemmeService();
        MariageService mariageService = new MariageService();

        // ===== Création des hommes =====
        Homme h1 = new Homme("SAFI", "SAID", "0600000001", "Rabat", sdf.parse("02/01/1960"));
        Homme h2 = new Homme("MOUAD", "ALI", "0600000002", "Casablanca", sdf.parse("15/06/1970"));
        Homme h3 = new Homme("HAMZA", "YASSINE", "0600000003", "Tanger", sdf.parse("10/08/1980"));
        Homme h4 = new Homme("KHALID", "OMAR", "0600000004", "Marrakech", sdf.parse("25/09/1975"));
        Homme h5 = new Homme("TARIQ", "AHMED", "0600000005", "Fès", sdf.parse("14/12/1985"));
        hommeService.create(h1); hommeService.create(h2); hommeService.create(h3);
        hommeService.create(h4); hommeService.create(h5);

        // ===== Création des femmes =====
        Femme f1 = new Femme("SALIMA", "RAMI", "0611111111", "Rabat", sdf.parse("12/05/1975"));
        Femme f2 = new Femme("AMAL", "ALI", "0622222222", "Casablanca", sdf.parse("03/07/1978"));
        Femme f3 = new Femme("WAFA", "ALAOUI", "0633333333", "Tanger", sdf.parse("09/09/1980"));
        Femme f4 = new Femme("KARIMA", "ALAMI", "0644444444", "Agadir", sdf.parse("11/02/1982"));
        Femme f5 = new Femme("NADIA", "BOUCHRA", "0655555555", "Fès", sdf.parse("06/10/1985"));
        Femme f6 = new Femme("SARA", "EL IDRISSI", "0666666666", "Rabat", sdf.parse("19/03/1988"));
        Femme f7 = new Femme("LAILA", "TAHIR", "0677777777", "Tanger", sdf.parse("27/04/1990"));
        Femme f8 = new Femme("HANANE", "MALAK", "0688888888", "Casablanca", sdf.parse("30/12/1992"));
        Femme f9 = new Femme("JIHANE", "SABIR", "0699999999", "Fès", sdf.parse("21/01/1995"));
        Femme f10 = new Femme("IMANE", "AZIZ", "0610000000", "Rabat", sdf.parse("10/06/1997"));
        femmeService.create(f1); femmeService.create(f2); femmeService.create(f3);
        femmeService.create(f4); femmeService.create(f5); femmeService.create(f6);
        femmeService.create(f7); femmeService.create(f8); femmeService.create(f9); femmeService.create(f10);

        // ===== Rechargement des entités persistées =====
        h1 = hommeService.findById(h1.getId());
        h2 = hommeService.findById(h2.getId());
        h3 = hommeService.findById(h3.getId());
        h4 = hommeService.findById(h4.getId());
        h5 = hommeService.findById(h5.getId());
        f1 = femmeService.findById(f1.getId());
        f2 = femmeService.findById(f2.getId());
        f3 = femmeService.findById(f3.getId());
        f4 = femmeService.findById(f4.getId());
        f5 = femmeService.findById(f5.getId());
        f6 = femmeService.findById(f6.getId());
        f7 = femmeService.findById(f7.getId());
        f8 = femmeService.findById(f8.getId());
        f9 = femmeService.findById(f9.getId());
        f10 = femmeService.findById(f10.getId());

        // ===== Mariages =====
        mariageService.create(new Mariage(h1, f4, sdf.parse("03/09/1989"), sdf.parse("03/09/1990"), 0)); // échec
        mariageService.create(new Mariage(h1, f1, sdf.parse("03/09/1990"), null, 4)); // en cours
        mariageService.create(new Mariage(h1, f2, sdf.parse("03/09/1995"), null, 2)); // en cours
        mariageService.create(new Mariage(h1, f3, sdf.parse("04/11/2000"), null, 3)); // en cours
        mariageService.create(new Mariage(h2, f5, sdf.parse("01/01/2005"), null, 2));
        mariageService.create(new Mariage(h2, f6, sdf.parse("01/01/2008"), null, 1));
        mariageService.create(new Mariage(h3, f7, sdf.parse("01/01/2010"), null, 0));
        mariageService.create(new Mariage(h4, f8, sdf.parse("01/01/2012"), null, 2));
        mariageService.create(new Mariage(h5, f9, sdf.parse("01/01/2015"), null, 1));

        // ===== Affichage demandé =====
        System.out.println("\nNom : " + h1.getNom() + " " + h1.getPrenom());
        System.out.println("Mariages en cours :");
        List<Mariage> enCours = mariageService.getMariagesParHomme(h1.getId());
        int cpt = 1;
        for (Mariage m : enCours) {
            if (m.getDateFin() == null) {
                System.out.printf("%d. Femme : %-15s  Date Début : %s  Nbr Enfants : %d%n",
                        cpt++, m.getFemme().getNom() + " " + m.getFemme().getPrenom(),
                        sdf.format(m.getDateDebut()), m.getNbrEnfant());
            }
        }

        System.out.println("\nMariages échoués :");
        cpt = 1;
        for (Mariage m : enCours) {
            if (m.getDateFin() != null) {
                System.out.printf("%d. Femme : %-15s  Date Début : %s  Date Fin : %s  Nbr Enfants : %d%n",
                        cpt++, m.getFemme().getNom() + " " + m.getFemme().getPrenom(),
                        sdf.format(m.getDateDebut()), sdf.format(m.getDateFin()), m.getNbrEnfant());
            }
        }
    }
}
