package chapter07.Exercises;

import java.util.Arrays;
import java.util.Scanner;

public class Exercise07_17_SortStudent {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter number of student: ");
        int number = input.nextInt();

        String[] studentName = new String[number];
        int[] studentScore = new int[number];

        //fill the students array
        for (int i = 0; i < number; i++) {
            System.out.println("Enter name " + (i + 1) + ". student");
            studentName[i] = input.next();
            System.out.println("Enter score " + (i + 1) + ". student");
            studentScore[i] = input.nextInt();
        }
        sortStudents(studentName, studentScore);
    }

    public static void sortStudents(String[] name, int[] score) {
        int minScore;
        int minIndex;
        String minName;
        for (int i = 0; i < score.length; i++) {
            minScore = score[i];
            minIndex = i;
            minName = name[i];
            for (int j = i + 1; j < score.length; j++) {
                if (minScore > score[j]) {
                    minScore = score[j];
                    minIndex = j;
                    minName = name[j];
                }
            }
            // if minIndex changed
            if (minIndex != i) {
                score[minIndex]=score[i];
                name [minIndex]=name[i];
                score[i] = minScore;
                name[i] = minName;
            }
        }
        System.out.println("Decreasing Order of class");
        for (int i = 0; i < name.length; i++) {
            System.out.println(name[i]+" : "+score[i]);
        }
    }
}
