package com.ygo.organizer.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;



@Entity
public class Card{


    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String cardId;
    private String cardName;
    private String rarity;

    public Card(String cardId, String cardName,String rarity){
        this.cardId = cardId;
        this.cardName = cardName;
        this.rarity = rarity;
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