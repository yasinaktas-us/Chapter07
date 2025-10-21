package chapter07.Exercises;

import java.util.Scanner;

public class Exercise07_19_IsListSorted {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter list: ");
        int[] list = new int[input.nextInt()];

        for (int i = 0; i < list.length; i++) {
            list[i]=input.nextInt();
        }
        if(isSorted(list))
            System.out.println("The list is already sorted");
        else
            System.out.println("The list not sorted");

    }
    public static boolean isSorted(int[] list){
        //"length-1" for block the 'OutOfBoundsException' error in the last element
        for (int i = 0; i < list.length-1; i++) {
            if (list[i] > list[i+1]) {
                return false;
            }
        }
        return true;
    }

}
