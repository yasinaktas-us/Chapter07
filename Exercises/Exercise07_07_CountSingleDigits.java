package chapter07.Exercises;

public class Exercise07_07_CountSingleDigits {
    public static void main(String[] args) {
        int[] numbers = new int[100];


        displayCounts(randomNumbers(numbers));
    }
    public static int[] randomNumbers(int[] numbers){

        // counts for the number (0s...9s)
        int[] counts = new int[10];
        for (int i = 0; i < numbers.length; i++) {
            int random = (int)(Math.random()*10);
            counts[random]++;
        }
        return counts;
    }
    public static void displayCounts(int[] counts){
        for (int i = 0; i < counts.length; i++) {
            System.out.println(i+"'s are "+counts[i]);
        }
    }
}
