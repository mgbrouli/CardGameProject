package org.example;


import org.example.domain.Deck;
import org.example.domain.Player;
import org.example.entities.CardEntity;
import org.example.repository.CardLoader;
import org.example.repository.CardRepository;

import java.util.List;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Iniciando Backend do Card Game ===");

        CardRepository repository = CardRepository.getInstance();

        String filePath = "cards.txt";
        List<CardEntity> cardsFromFile = CardLoader.loadCardsFromResources(filePath);

        for(CardEntity card : cardsFromFile){
            repository.register(card);
        }

        System.out.println("Total de cartas carregadas : " + repository.getAllCards().size());


        Deck deckP1 = new Deck();
        Deck deckP2 = new Deck();

        for(int i = 0; i < 40; i++){
            CardEntity ramdomCard = cardsFromFile.get(i % cardsFromFile.size());
            deckP1.addCard(ramdomCard);
            deckP2.addCard(ramdomCard);
        }

        Player player1 = new Player(1L, "Yugi", deckP1);
        Player player2 = new Player(2L, "Kaiba", deckP2);

        player1.getDeck().suffler();
        player2.getDeck().suffler();

        System.out.println("\n--- Partida Iniciada ---");


        player1.drawCards(5);
        player2.drawCards(5);

        System.out.println("\nMão do " + player1.getName() + ":");
        player1.getHand().forEach(c ->
                System.out.println("- " + c.getName() + " [ATK: " + c.getAtkPoint() + "]")
        );

        System.out.println("\nCartas restantes no Deck do " + player1.getName() + ": " + player1.getDeck().getRemainSize());
    }
}