package com.ehei.gi4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ManagementProduitTest {

    private ManagementProduit management;

    // S’exécute avant chaque test
    @BeforeEach
    void setUp() {
        management = new ManagementProduit();
    }

    // TEST CREATE
    @Test
    void testAjouterProduit() {
        Produit p = new Produit(1, "Clavier", 150.0, 10);
        management.ajouterProduit(p);

        assertEquals(1, management.getProduits().size());
    }

    // TEST READ (chercherParId)
    @Test
    void testChercherParId() {
        Produit p = new Produit(1, "Souris", 80.0, 5);
        management.ajouterProduit(p);

        Produit resultat = management.chercherParId(1);

        assertNotNull(resultat);
        assertEquals("Souris", resultat.getLibelle());
    }

    // TEST UPDATE
    @Test
    void testModifierProduit() {
        Produit p = new Produit(1, "Ecran", 1200.0, 3);
        management.ajouterProduit(p);

        boolean modifie = management.modifierProduit(1, "Ecran HD", 1500.0, 2);

        assertTrue(modifie);
        assertEquals("Ecran HD", management.chercherParId(1).getLibelle());
    }

    // TEST DELETE
    @Test
    void testSupprimerProduit() {
        Produit p = new Produit(1, "PC", 5000.0, 1);
        management.ajouterProduit(p);

        boolean supprime = management.supprimerProduit(1);

        assertTrue(supprime);
        assertEquals(0, management.getProduits().size());
    }
}

