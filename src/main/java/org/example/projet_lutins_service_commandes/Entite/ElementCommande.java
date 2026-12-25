package org.example.projet_lutins_service_commandes.Entite;

import jakarta.persistence.Embeddable;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

@Embeddable
public class ElementCommande {
    @Enumerated(EnumType.STRING)
    private Catalogue cadeau;


    private int quantiteDemandee;
    private int quantiteReservee;

    //JPA
    protected ElementCommande() {
    }



    public ElementCommande(Catalogue cadeau, int quantiteDemandee) {
        this.cadeau = cadeau;
        this.quantiteDemandee = quantiteDemandee;
        this.quantiteReservee = 0;
    }

    public int getQuantiteManquante() {
        return quantiteDemandee - quantiteReservee;
    }


    public void enregistrerReservation(int quantite) {
        if (quantite<1 || quantite>getQuantiteManquante()) {
            throw new IllegalArgumentException("Réservation incohérente pour " + cadeau + " : " + quantite);
        }
        quantiteReservee += quantite;
    }

    public Catalogue getCadeau() {
        return cadeau;
    }
    public int getQuantiteDemandee() {
        return quantiteDemandee;
    }
    public int getQuantiteReservee() {
        return quantiteReservee;
    }
}
