package chapter07.Exercises;

import java.util.Scanner;

public class Exercise07_18_BubbleSort {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] list = new int[10];

        System.out.println("Enter list: ");
        for (int i = 0; i < list.length; i++) {
            list[i] = input.nextInt();
        }
        list = bubbleSort(list);
        for (int i = 0; i < list.length; i++) {
            System.out.print(list[i]+" ");
        }
    }
    public static int[] bubbleSort(int[] list) {
        for (int i = 0; i < list.length-1; i++) {
            for (int j = 0; j < (list.length-1)-i; j++) {
                if (list[j]>list[j+1]) {
                    int temp = list[j];
                    list[j]=list[j+1];
                    list[j+1]=temp;
                }
            }
        }
        return list;
    }
}
