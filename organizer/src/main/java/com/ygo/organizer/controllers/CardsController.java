package com.ygo.organizer.controllers;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.ygo.organizer.entities.Card;
import com.ygo.organizer.repos.CardRepo;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RestController
public class CardsController {
    private final CardRepo cardRepo;

    public CardsController(CardRepo cardRepo) {
        this.cardRepo = cardRepo;
    }

    @GetMapping("/cards")
    public List<Card> getAllCards() {
        return this.cardRepo.findAll();
    }

    @GetMapping("/cards/{id}")
    public ResponseEntity<Card> getMethodName(@PathVariable Long id) {
            return this.cardRepo.findById(id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/cards")
    public ResponseEntity<Card> addCard(@RequestBody Card card) {
        card.setId(null);

        Card savedState = this.cardRepo.save(card);
        return ResponseEntity
                .created(URI.create("/cards/" + savedState.getId()))
                .body(savedState);
    }

}
