package chapter07.Exercises;

import java.util.Scanner;

public class Exercise07_33_ChineseZodiac {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] zodiac = {"Monkey","Roaster","Dog","Pig","Rat","Ox","Tiger","Rabbit","Dragon","Snake","Horse","Sheep"};

        System.out.println("Enter a year");
        int year = input.nextInt();


        System.out.println("The year of the " +
                zodiac[year%12]);
    }
}
