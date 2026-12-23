package org.example.projet_lutins_service_commandes.Entite;

import jakarta.persistence.*;

@Entity
public class Commande {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String enfant;

    @Enumerated(EnumType.STRING)
    private String zoneGeo;

    protected Commande() {
        // requis par JPA
    }

    public Commande(String enfant, String zoneGeo) {
        this.enfant = enfant;
        this.zoneGeo = zoneGeo;
    }

    public Long getId() { return id; }
    public String getEnfant() { return enfant; }
    public String getZoneGeo() { return zoneGeo; }
}