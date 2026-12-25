package org.example.projet_lutins_service_commandes.api;

import org.example.projet_lutins_service_commandes.Entite.Commande;
import org.example.projet_lutins_service_commandes.Entite.CommandeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/commandes")
public class CommandeController {
    private final CommandeRepository repository;

    public CommandeController(CommandeRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Commande deposCommande(@RequestBody Commande commande) {
        return repository.save(commande);
    }

    @GetMapping
    public List<Commande> ListerCommandes() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public Commande consulterCommande(@PathVariable("id") Long id){
        return repository.findById(id).orElse(null);
        //return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
}
