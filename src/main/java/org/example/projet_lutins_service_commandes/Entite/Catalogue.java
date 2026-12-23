package org.example.projet_lutins_service_commandes.Entite;

public enum Catalogue {
    OURS("Ours en peluche"),
    TRAIN("Train en bois"),
    POUPEE("Poupée"),
    PUZZLE("Puzzle"),
    LIVRE("Livre"),
    BALLON("Ballon"),
    ROBOT("Robot"),
    VELO("Vélo");


    private final String libelle;

    Catalogue(String lib){
        this.libelle = lib;
    }

    public String getLibelle() {
        return libelle;
    }
}
