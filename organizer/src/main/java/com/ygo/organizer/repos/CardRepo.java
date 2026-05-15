package com.ygo.organizer.repos;

import com.ygo.organizer.entities.Card;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CardRepo extends JpaRepository<Card,Long> {

    List<Card> findByCardId(String cardId);
    List<Card> findByCardName(String cardName);
}
