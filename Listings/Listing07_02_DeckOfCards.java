package chapter07.Listings;

public class Listing07_02_DeckOfCards {
    public static void main(String[] args) {
        int[] deck = new int[52];
        String[] suits = {"Spades", "Hearts", "Diamonds", "Clubs"};
        String[] ranks = {"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};

        for (int i = 0; i < deck.length; i++) {
            deck[i]=i;
        }

        for (int i = 0; i < deck.length; i++) {
            int random = (int) Math.random()*deck.length;
            int temp = deck[i];
            deck[i]=deck[random];
            deck[random]=temp;
        }
        for (int i = 0; i < 4; i++) {
            //suit of a card
            String suit = suits[deck[i]/13];

            //rank of a card
            String rank = ranks[deck[i]%13];

            System.out.println(suit+" "+rank);
        }

    }
}
