package arithmetic;

public class ArithmeticBase {

    public enum Operation {
        PLUS, MINUS, TIMES, DIVIDE
    }

    private Operation operation;

    public ArithmeticBase(Operation operation) {
        this.operation = operation;
    }

    public double calculate(double x, double y) {

        switch (operation) {

            case PLUS:
                return x + y;

            case MINUS:
                return x - y;

            case TIMES:
                return x * y;

            case DIVIDE:
                if (y == 0) {
                    System.out.println("Cannot divide by zero");
                    return 0;
                }
                return x / y;

            default:
                return 0;
        }
    }
}

