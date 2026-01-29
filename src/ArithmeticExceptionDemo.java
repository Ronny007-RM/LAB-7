class ArithmeticExceptionDemo {
    public static void main(String[] args) {

        // Operand values mentioned in the program
        int a = 10;
        int b = 0;   // Causes ArithmeticException

        try {
            int result = a / b;
            System.out.println("Result: " + result);
        }
        catch (ArithmeticException e) {
            System.out.println("ArithmeticException caught by try-catch-finally block");
        }
        finally {
            System.out.println("Finally block executed");
        }
    }
}

