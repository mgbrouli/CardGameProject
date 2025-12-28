package org.example.domain;

import org.example.entities.CardEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Player {

    private Long id;
    private String name;
    private Integer lifePoints;
    private Deck deck;
    private List<CardEntity> hand;
    private List<CardEntity> graveyard;
    private List<CardEntity> field;

    public Player(Long id, String name, Deck deck){
        this.id = id;
        this.name = name;
        this.deck = deck;
        this.lifePoints = 4000;
        this.hand = new ArrayList<>();
        this.graveyard = new ArrayList<>();
        this.field = new ArrayList<>();
    }


    public void drawCards(int amount){
        for(int i = 0; i < amount; i++){
            if(!deck.isEmpty()){
                CardEntity drawCard = deck.drawCard();
                hand.add(drawCard);
                System.out.println(name + " comprou: " + drawCard.getName() + " (ID: "+ drawCard.getId() + ")");

            }
        }
    }

    public void cardField(Long cardId){
        Optional<CardEntity> cardToPlay = hand.stream()
                .filter(c -> c.getId().equals(cardId))
                .findFirst();

        cardToPlay.ifPresent(card ->{
            hand.remove(card);
            field.add(card);
            System.out.println(name + " jogou " + card.getName() + " no campo.");
        });


    }

    public void takeDamage(int damage){
        this.lifePoints -= damage;
        if(this.lifePoints <0) this.lifePoints = 0;

    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public Integer getLifePoints() { return lifePoints; }
    public Deck getDeck() {return deck;}
    public List<CardEntity> getHand() { return hand; }
    public List<CardEntity> getField() { return field; }
    public List<CardEntity> getGraveyard() { return graveyard; }



}
