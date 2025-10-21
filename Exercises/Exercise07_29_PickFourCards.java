package chapter07.Exercises;

public class Exercise07_29_PickFourCards {
    public static void main(String[] args) {
        int[] cards = new int[4];
        String[] groups = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] ranks = {"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};


        chooseCards(groups, ranks, cards);
    }

    public static void chooseCards(String[] groups, String[] ranks, int[] cards) {

        int sum;
        do {
            sum = 0;
            for (int i = 0; i < cards.length; i++) {
                int random = (int) (Math.random() * 52);
                cards[i] = random;
                sum += (random % 13) + 1;
            }
        }
        while (sum != 24);

        displayCards(groups, ranks, cards);

    }

    public static void displayCards(String[] groups, String[] ranks, int[] choice) {
        for (int i = 0; i < choice.length; i++) {
            String group = groups[(choice[i]) / 13];
            String rank = ranks[(choice[i]) % 13];

            System.out.println(group + " " + rank);

        }
    }
}
