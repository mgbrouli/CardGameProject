package org.example.logic;

import org.example.domain.Player;

public class GameManager {

    private Player player1;
    private Player player2;
    private Player activePlayer;
    private int turnCount;

    public GameManager(Player p1, Player p2){
        this.player1 = p1;
        this.player2 = p2;
        this.activePlayer = p1;
        this.turnCount = 1;
    }


    public void nextTurn(){
        activePlayer = (activePlayer == player1) ? player2 : player1;
        turnCount++;
        activePlayer.drawCards(1);
        System.out.println("Turno " + turnCount + " Vez de: " + activePlayer.getName());
    }


    public Player getActivePlayer(){
        return activePlayer;
    }

}
