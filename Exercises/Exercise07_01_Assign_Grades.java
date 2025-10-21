package chapter07.Exercises;

import java.util.Scanner;

public class Exercise07_01_Assign_Grades {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter the number of students: ");
        int student = input.nextInt();
        int[] score = new int[student];
        char[] grade = new char[student];


        System.out.print("Enter " + score.length + " scores: ");
        for (int i = 0; i < score.length; i++) {
            score[i] = input.nextInt();
        }
        int bestScore = bestScore(score);
        enterGrades(bestScore, score, grade);
    }

    public static int bestScore(int[] score) {
        int bestScore = 0;
        for (int i = 0; i < score.length; i++) {
            if (score[i] > bestScore)
                bestScore = score[i];
        }
        return bestScore;
    }

    public static void enterGrades(int bestScore, int[] score, char[] grade) {
        for (int i = 0; i < score.length; i++) {
            if (score[i]>=bestScore-10)
                grade[i]='A';
            else if (score[i]>=bestScore-20)
                grade[i]='B';
            else if (score[i]>=bestScore-30)
                grade[i]='C';
            else if (score[i]>=bestScore-40)
                grade[i]='D';
            else
                grade[i]='F';
        }
        displayGrades(score,grade);
    }
    public static void displayGrades(int[] score, char[] grade){
        for (int i = 0; i < score.length; i++) {
            System.out.println("Student "+(i+1)+" score is "+ score[i]+" and grade is "+grade[i]);
        }
    }
}
