package com.ygo.organizer.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ygo.organizer.entities.Card;
import com.ygo.organizer.repos.CardRepo;

@RestController
public class CardsController {
    private final CardRepo cardRepo;

    public CardsController(CardRepo cardRepo) {
        this.cardRepo = cardRepo;
    }

    @GetMapping("/cards")
    public List<Card> getAllCards(){
        return this.cardRepo.findAll();
    }
}
