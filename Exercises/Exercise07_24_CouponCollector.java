package chapter07.Exercises;

public class Exercise07_24_CouponCollector {
    public static void main(String[] args) {
        int[] cards = new int[52];

        String[] groups = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] ranks = {"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};

        for (int i = 0; i < cards.length; i++) {
            cards[i] = i;
        }
        collectorCards(groups, ranks, cards);
    }

    public static void collectorCards(String[] groups, String[] ranks, int[] cards) {
        int[] choice = new int[4];  // array for cards
        int[] eachGroup = new int[4];   //array for groups
        int collectorCount = 0;
        int counter = 0;
        do {
            eachGroup = new int[4];
            for (int i = 0; i < choice.length; i++) {
                int random = (int) (Math.random() * 52);
                eachGroup[random / 13]++;
                choice[i] = random;
                counter++;
                System.out.println(counter+"  " +random);
            }
            collectorCount++;

        }
        while (!hasCoupon(eachGroup));

        for (int i = 0; i < choice.length; i++) {
            String group = groups[choice[i] / 13];
            String rank = ranks[(choice[i]) % 13];

            System.out.println(rank + " of " + group);

        }
        System.out.println("Number of picks: " + collectorCount);
    }

    public static boolean hasCoupon(int[] counts) {
        boolean hasCoupon = true;
        for (int i = 0; i < counts.length; i++) {
            if (counts[i] != 1) {
                hasCoupon = false;
                break;
            }
        }
        return hasCoupon;
    }


}
