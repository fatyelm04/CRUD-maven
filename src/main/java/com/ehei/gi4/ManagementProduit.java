package com.ehei.gi4;

import java.util.ArrayList;
import java.util.List;

public class ManagementProduit {

    // Liste des produits (simulation base de données)
    private List<Produit> produits = new ArrayList<>();

    // CREATE : Ajouter un produit
    public void ajouterProduit(Produit produit) {
        produits.add(produit);
        System.out.println("Produit ajouté avec succès");
    }

    // READ : Afficher tous les produits
    public void afficherProduits() {
        if (produits.isEmpty()) {
            System.out.println("Aucun produit disponible");
        } else {
            for (Produit p : produits) {
                System.out.println(p);
            }
        }
    }

    // READ : Chercher un produit par ID
    public Produit chercherParId(int id) {
        for (Produit p : produits) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // UPDATE : Modifier un produit
    public boolean modifierProduit(int id, String libelle, double price, int quantity) {
        Produit p = chercherParId(id);
        if (p != null) {
            p.setLibelle(libelle);
            p.setPrice(price);
            p.setQuantity(quantity);
            return true;
        }
        return false;
    }

    // DELETE : Supprimer un produit
    public boolean supprimerProduit(int id) {
        Produit p = chercherParId(id);
        if (p != null) {
            produits.remove(p);
            return true;
        }
        return false;
    }

    // Getter (utile pour les tests JUnit)
    public List<Produit> getProduits() {
        return produits;
    }


}
