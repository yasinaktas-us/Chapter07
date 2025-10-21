package chapter07.Exercises;

import java.util.Scanner;

public class Exercise07_04_AnalyzeScores {
    public static void main(String[] args) {

        int[] numbers = new int[2];

        analyze(fillTheArray(numbers));
    }

    public static int[] fillTheArray(int[] array) {
        Scanner input = new Scanner(System.in);
        int count = 0;
        System.out.println("Enter a number");
        do {
            int number = input.nextInt();
            if (number > 0) {
                if(array[array.length-1]!=0){
                    int[] newArray = new int[array.length * 2];
                    for (int i = 0; i < array.length; i++) {
                        newArray[i] = array[i];
                    }
                    array=newArray;
                }
                array[count] = number;
                count++;
            } else
                break;
        }
        while (true);

        return array;
    }

    public static void analyze(int[] array) {
        int sum = 0;
        int above = 0;
        int below = 0;
        for (int i = 0; i < array.length; i++) {
            sum+=array[i];
        }
        int average = sum / array.length;
        for (int i = 0; i < array.length; i++) {
            if(array[i]>=average)
                above++;
            else
                below++;
        }
        System.out.println("Average: "+average+"" +
                "\n"+ "Above: "+above+
                "\n"+ "Below: "+below);
    }
}
