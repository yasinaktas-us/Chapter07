package chapter07.Exercises;

import java.util.Scanner;

public class Exercise07_21_BeanMachine {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of balls to drop: ");
        int[] balls =new int[input.nextInt()] ;

        System.out.print("Enter the number of slots in the bean machine: ");
        int[] slots = new int[input.nextInt()];

        slots = dropBalls(balls,slots);
        displayBallsLocation(slots);
    }
    public static int[] dropBalls(int[] balls, int[] slots){
        for (int i = 0; i < balls.length; i++) {
            int countRight=0;
            char[] path = new char[slots.length-1];
            for (int j = 0; j < slots.length-1; j++) {
                // random left=0 right=1
                int random = (int)(Math.random()*2);
                if (random==0)
                    path[i]='L';
                if (random==1) {
                    path[i] = 'R';
                    countRight++;
                }
                System.out.print(path[i]);
            }
            slots[countRight]++;
            System.out.println();
        }
        System.out.println("\n");
        return slots;
    }
    public static void displayBallsLocation(int[] slots){
        for (int i = 0; i < slots.length; i++) {
            System.out.print("Slot "+i+" --> ");
            if (slots[i]!=0){
                for (int j = 0; j < slots[i]; j++) {
                    System.out.print("O");
                }
            }
            System.out.println();
        }
    }
}
