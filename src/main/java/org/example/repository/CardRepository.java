package org.example.repository;

import org.example.entities.CardEntity;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;


public class CardRepository {

    private final Map<Long, CardEntity> masterCards = new HashMap<>();

    private static CardRepository instance;

    private CardRepository() {
    }

    public static CardRepository getInstance() {
        if (instance == null) {
            instance = new CardRepository();
        }
        return instance;
    }


    public void register(CardEntity card) {
        masterCards.put(card.getId(), card);
        System.out.println("Card registrado: [" + card.getId() + "] " + card.getName());
    }


    public CardEntity getCard(Long id) {
        return masterCards.get(id);
    }

    public Collection<CardEntity> getAllCards() {
        return masterCards.values();
    }
}
