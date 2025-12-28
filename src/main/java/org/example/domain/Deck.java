package org.example.domain;


import org.example.entities.CardEntity;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;


public class Deck {

    private final LinkedList<CardEntity> cards = new LinkedList<>();
    private static final int MAX_CAPACITY = 40;


    public void addCard(CardEntity card){
        if(cards.size() > 40){
            throw new IllegalStateException("O deck já atingiu o limite de "+ MAX_CAPACITY + " cartas.");
        }
        cards.add(card);
    }


    public void suffler(){
        Collections.shuffle(cards);

    }


    public CardEntity drawCard(){
        if(cards.isEmpty()){
            throw new NoSuchElementException("O deck está vazio! Game over ou Deck Out?");

        }
        return cards.removeLast();
    }

    public int getRemainSize(){
        return  cards.size();
    }

    public boolean isEmpty(){
        return cards.isEmpty();
    }

    public List<CardEntity> getCard(){
        return Collections.unmodifiableList(cards);
    }

}
