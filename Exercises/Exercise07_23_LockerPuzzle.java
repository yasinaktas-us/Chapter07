package chapter07.Exercises;

public class Exercise07_23_LockerPuzzle {
    public static void main(String[] args) {
        boolean[] locker = new boolean[100];

        locker = changeLocker(locker);

        System.out.println("Open Lockers");
        displayLockers(locker);
    }

    public static boolean[] changeLocker(boolean[] locker) {
        for (int i = 0; i < locker.length; i++) {
            if (locker[i] == false)
                locker[i] = true;
            else if (locker[i] == true) {
                locker[i] = false;
            }
            for (int j = i + 1; j < locker.length; j++) {
                if (locker[j] == false)
                    locker[j] = true;
                else if (locker[j] == true) {
                    locker[j] = false;
                }
            }
        }
        return locker;
    }
    public static void displayLockers(boolean[] locker){
        for (int i = 0; i < locker.length; i++) {
            if(locker[i]==true)
                System.out.print((i+1)+" ");
            if((i+1)%10==0)
                System.out.println();
        }
    }
}
