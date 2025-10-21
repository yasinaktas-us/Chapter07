package chapter07.Exercises;

public class Exercise07_22_EightQueen {
    public static void main(String[] args) {

        placeQueens();
    }

    public static void placeQueens() {
        char[] mainRow = new char[8];
        int countRow = 0;
        int diagonalLeft1, diagonalLeft2=0;
        int diagonalRight1, diagonalRight2=0;
        for (int i = 0; i < 8; i++) {
            int random;
            char[] row;
            do {
                do {
                    random = (int) (Math.random() * 8);
                    row = new char[8];
                    row[random] = 'Q';
                } while (mainRow[random] == row[random]);
                mainRow[random]=row[random];
                diagonalLeft1=random-countRow;
                diagonalRight1=random+countRow;
                if (diagonalLeft1<0)
                    diagonalLeft1=countRow-random;
            } while (diagonalLeft1==diagonalRight2 && diagonalRight1==diagonalLeft2);
            diagonalRight2=diagonalLeft1;
            diagonalLeft2=diagonalRight1;
            countRow++;


            for (int j = 0; j < row.length; j++) {
                System.out.print("|" + row[j]);
            }
            System.out.println("|");
        }


    }
}

