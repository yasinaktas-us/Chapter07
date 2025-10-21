package chapter07.Exercises;

public class Exercise07_13_RandomNumberChooser {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4};
        //getRandom(numbers);
        System.out.println(getRandom(numbers));

    }

    public static int getRandom(int... numbers) {
        int random = (int) ((Math.random() * 54) + 1);
        for (int i =0; i<numbers.length;i++) {
            if (numbers[i] == random) {
               return getRandom(numbers);
            }
        }
        return random;
    }
}
