package chapter07.Exercises;

public class Exercise07_06_RevisePrimeNumber {
    public static void main(String[] args) {
        int[] primeNumbers = new int[50];
        int count = 0;       //counter of prime numbers
        int number = 2;       //first prime number

        System.out.println("The first 50 prime numbers are \n");

        while (count < primeNumbers.length) {

            if (isPrime(number)) {
                primeNumbers[count]=number;
                count++;

                if (count % 10 == 0)
                    System.out.println(number);
                else
                    System.out.print(number + "\t");
            }
            number++;


        }
    }

    public static boolean isPrime(int number) {
        boolean isPrime = true;

        for (int div = 2; div <= (int)Math.sqrt(number); div++)
            if (number % div == 0) {
                isPrime = false;
                break;
            }
        return isPrime;
    }

}
