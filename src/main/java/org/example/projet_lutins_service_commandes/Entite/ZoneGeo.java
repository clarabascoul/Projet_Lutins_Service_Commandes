package org.example.projet_lutins_service_commandes.Entite;


public enum ZoneGeo {
    AF("Afrique"),
    EU("Europe"),
    AM("Amérique"),
    AS("Asie"),
    OC("Océanie");

    private final String libelle;

    ZoneGeo(String libelle) {
        this.libelle = libelle;
    }

    public String getLibelle() {
        return libelle;
    }
}