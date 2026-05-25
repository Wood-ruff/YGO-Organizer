package com.ygo.organizer.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;

@Entity
public class Card {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank
    private String cardId;
    @NotBlank
    private String cardName;
    private String rarity;

    public Card(String cardId, String cardName, String rarity) {
        this.cardId = cardId;
        this.cardName = cardName;
        this.rarity = rarity;
    }

    public Card() {
    }

    public void setCardId(String cardId) {
        this.cardId = cardId;
    }

    public void setCardName(String cardName) {
        this.cardName = cardName;
    }

    public void setRarity(String rarity) {
        this.rarity = rarity;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getCardId() {
        return cardId;
    }

    public String getCardName() {
        return cardName;
    }

    public String getRarity() {
        return rarity;
    }
}
