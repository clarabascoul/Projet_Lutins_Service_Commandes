package org.example.projet_lutins_service_commandes.Entite;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommandeRepository extends JpaRepository<Commande, Long> {

    List<Commande> findByStatutOrderByIdAsc(StatutCommande statut);

}
