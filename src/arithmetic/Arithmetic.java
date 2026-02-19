package arithmetic;

import java.util.Scanner;

public class Arithmetic {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double n = in.nextDouble();

        System.out.print("Enter second number: ");
        double m = in.nextDouble();

        System.out.print("Enter operation (PLUS, MINUS, TIMES, DIVIDE): ");
        String input = in.next().toUpperCase();

        ArithmeticBase.Operation op =
                ArithmeticBase.Operation.valueOf(input);

        ArithmeticBase r = new ArithmeticBase(op);

        double result = r.calculate(n, m);

        System.out.println("Final Result: " + result);
    }
}
