package chapter07.Exercises;

import java.util.Scanner;

public class Exercise07_26_StrictlyIdenticalArrays {
    public static void main(String[] args) {

        System.out.println("Enter list1: ");
        int[] list1 = fillTheList();

        System.out.println("Enter list2: ");
        int[] list2 = fillTheList();

        boolean isEquals = equals(list1,list2);
        if (isEquals)
            System.out.println("Two lists are strictly identical");
        else
            System.out.println("Two lists are not strictly identical");

    }
    public static int[] fillTheList(){
        Scanner input = new Scanner(System.in);
        int[] list = new int[input.nextInt()];
        for (int i = 0; i < list.length; i++) {
            list[i] = input.nextInt();
        }
        return list;
    }
    public static boolean equals(int[] list1, int[] list2){
        boolean isEquals = false;
        for (int i = 0; i < list1.length; i++) {
            if (list1[i]==list2[i])
                isEquals =true;
            else
                isEquals =false;

        }
        return isEquals;
    }
}
