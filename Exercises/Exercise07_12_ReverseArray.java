package chapter07.Exercises;

import java.util.Scanner;

public class Exercise07_12_ReverseArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] array = new int[10];

        System.out.println("Enter ten numbers: ");
        for (int i = 0; i < array.length; i++) {
            array[i]=input.nextInt();
        }
        reverse(array);
    }
    public static void reverse(int[] array){
        int[] reverse= new int[array.length];
        for (int i = 0; i < array.length; i++) {
            reverse[(reverse.length)-i-1]=array[i];
        }
        for (int i = 0; i < reverse.length; i++) {
            System.out.println(reverse[i]);
        }
    }
   
}
