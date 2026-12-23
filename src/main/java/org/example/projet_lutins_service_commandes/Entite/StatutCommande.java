package org.example.projet_lutins_service_commandes.Entite;

public enum StatutCommande {
    ENREGISTREE("Liste enregistrée"),
    ATTENTE_CADEAUX("En attente de cadeaux"),
    RESERVES("Tous les cadeaux sont réservés"),
    COLIS_PRET("Colis prêt"),
    LIVRAISON("En cours de livraison"),
    LIVREE("Livrée");

    private final String libelle;

    StatutCommande(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}
