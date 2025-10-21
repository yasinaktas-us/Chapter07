package chapter07.Exercises;

import java.util.Scanner;

public class Exercise07_25_QuadraticEquations {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double[] equation = new double[3];

        System.out.println("Enter a, b, c:");
        for (int i = 0; i < equation.length; i++) {
            equation[i] = input.nextDouble();
        }
        double[] roots = new double[2];
        int value = solveQuadratic(equation, roots);

        System.out.println("Number of roots: "+value);
        System.out.println("The roots are: "+roots[0]+" and "+roots[1]);

    }

    public static int solveQuadratic(double[] eqn, double[] roots) {

        double disc = (eqn[1] * eqn[1]) - (4 * eqn[0] * eqn[2]);

        double r1 = ((-eqn[1]) + (Math.pow(disc, 0.5))) / (2 * eqn[0]);
        double r2 = ((-eqn[1]) - (Math.pow(disc, 0.5))) / (2 * eqn[0]);

        if (disc > 0) {
            roots[0]=(int)(r1*100)/100.000;
            roots[1]=(int)(r2*100)/100.000;
            return 2;
        } else if (disc == 0) {
            roots[0]=(int)(r1*100)/100.000;
            return 1;
        } else
        return 0;
    }
}
