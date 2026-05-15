package com.ygo.organizer.repos;

import com.ygo.organizer.entities.Deck;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface DeckRepo extends JpaRepository<Deck,Long> {

    List<Deck> findByName(String name);
}
