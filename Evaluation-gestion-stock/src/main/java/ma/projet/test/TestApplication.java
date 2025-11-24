package ma.projet.test;

import ma.projet.classes.*;
import ma.projet.service.*;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class TestApplication {
    public static void main(String[] args) throws Exception {

        // ====== Instanciation des services ======
        CategorieService categorieService = new CategorieService();
        ProduitService produitService = new ProduitService();
        CommandeService commandeService = new CommandeService();
        LigneCommandeService ligneCommandeService = new LigneCommandeService();

        // ====== Création des catégories ======
        Categorie cat1 = new Categorie("C1", "Ordinateurs");
        Categorie cat2 = new Categorie("C2", "Accessoires");
        categorieService.create(cat1);
        categorieService.create(cat2);

        // ====== Création des produits ======
        Produit p1 = new Produit("ES12", 120, cat1);
        Produit p2 = new Produit("ZR85", 100, cat1);
        Produit p3 = new Produit("EE85", 200, cat2);
        Produit p4 = new Produit("MS65", 80, cat2);

        produitService.create(p1);
        produitService.create(p2);
        produitService.create(p3);
        produitService.create(p4);

        // ====== Création des commandes ======
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
        Commande c1 = new Commande(sdf.parse("14/03/2013"));
        Commande c2 = new Commande(sdf.parse("25/04/2013"));
        commandeService.create(c1);
        commandeService.create(c2);

        // ====== Lignes de commande ======
        LigneCommandeProduit l1 = new LigneCommandeProduit(7, p1, c1);
        LigneCommandeProduit l2 = new LigneCommandeProduit(14, p2, c1);
        LigneCommandeProduit l3 = new LigneCommandeProduit(5, p3, c1);
        LigneCommandeProduit l4 = new LigneCommandeProduit(3, p4, c2);

        ligneCommandeService.create(l1);
        ligneCommandeService.create(l2);
        ligneCommandeService.create(l3);
        ligneCommandeService.create(l4);

        // ======================
        // 🔹 AFFICHAGES DEMANDÉS
        // ======================

        System.out.println("\n=== Produits de la commande ID = " + c1.getId() + " ===");
        afficherProduitsCommande(c1, produitService, ligneCommandeService);

        System.out.println("\n=== Produits commandés entre 01/03/2013 et 30/03/2013 ===");
        Date d1 = sdf.parse("01/03/2013");
        Date d2 = sdf.parse("30/03/2013");
        List<Produit> produitsEntreDates = produitService.findProduitsCommandesEntreDates(d1, d2);
        produitsEntreDates.forEach(p -> System.out.println(p.getReference() + " - " + p.getPrix() + " DH"));

        System.out.println("\n=== Produits de la catégorie 'Ordinateurs' ===");
        produitService.findByCategorie(cat1).forEach(p -> System.out.println(p.getReference() + " - " + p.getPrix() + " DH"));

        System.out.println("\n=== Produits dont le prix > 100 DH ===");
        produitService.findProduitsPrixSup100().forEach(p -> System.out.println(p.getReference() + " - " + p.getPrix() + " DH"));
    }

    // ====== Méthode d'affichage formatée pour une commande ======
    private static void afficherProduitsCommande(Commande commande, ProduitService produitService, LigneCommandeService ligneService) {
        SimpleDateFormat sdf = new SimpleDateFormat("dd MMM yyyy");
        System.out.println("Commande : " + commande.getId() + "\tDate : " + sdf.format(commande.getDate()));
        System.out.println("Liste des produits :");
        System.out.printf("%-10s %-10s %-10s\n", "Référence", "Prix", "Quantité");

        ligneService.findAll().stream()
                .filter(l -> l.getCommande().getId() == commande.getId())
                .forEach(l -> {
                    Produit p = l.getProduit();
                    System.out.printf("%-10s %-10s %-10d\n", p.getReference(), p.getPrix() + " DH", l.getQuantite());
                });
    }
}
