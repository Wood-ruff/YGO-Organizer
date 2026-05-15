package com.ygo.organizer.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.ygo.organizer.entities.Deck;
import com.ygo.organizer.repos.DeckRepo;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;


@RestController
public class DeckController {
    private final DeckRepo deckRepo;

    public DeckController(DeckRepo deckRepo) {
        this.deckRepo = deckRepo;
    }
 
    
    @GetMapping("/decks")
    public List<Deck> getMethodName() {
        return this.deckRepo.findAll();
    }
    
}
