package com.pluralsight;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;


public class MainApp {
    static Scanner userInput = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.println("Welcome to blackjack!");
        System.out.print("how many players: ");
        int numberOfPlayers = userInput.nextInt();
        userInput.nextLine();


        /* HashMap<String, Hand> playerHand = new HashMap<>();

        for (int i = 1; i <= numberOfPlayers; i++){
            System.out.print("Enter player " + i + " name: ");
            String name = userInput.nextLine();

            playerHand.put(name, new Hand()); // gives player fresh hand
        }

        // deal 2 cards
        for(int i = 0; i < 2; i++) {
            for (String name : playerHand.keySet()) {
                playerHand.get(name).deal(deck.deal());
            }
        }*/

        System.out.print("Enter player 1 name: ");
        String player1Name = userInput.nextLine();

        System.out.print("Enter player 2 name: ");
        String player2Name = userInput.nextLine();

        Deck deck = new Deck();
        Hand player1Hand = new Hand();
        Hand player2Hand = new Hand();

        deck.shuffle();

        // deal 2 cards
        for(int i = 0; i < 2; i++) {
            player1Hand.deal(deck.deal());
            player2Hand.deal(deck.deal());
        }

        int player1HandValue = player1Hand.getValue();
        System.out.println(player1Name + " hand is worth " + player1HandValue);

        int player2HandValue = player2Hand.getValue();
        System.out.println(player2Name + " hand is worth " + player2HandValue);

        //winner
        if(player1HandValue > 21 && player2HandValue > 21){
            System.out.println("All Bust");
        }
        else if (player1HandValue > 21 && player2HandValue <= 21){
            System.out.println("Winner is " + player2Name);
        }else if (player2HandValue > 21 && player1HandValue <= 21){
        System.out.println("Winner is " + player1Name);
        }else if (player1HandValue == player2HandValue){
            System.out.println("tie");
        }else if (player1HandValue > player2HandValue){
            System.out.println("Winner is " + player1Name);
        } else if (player2HandValue > player1HandValue) {
            System.out.println("Winner is " + player2Name);
        }
    }
}
