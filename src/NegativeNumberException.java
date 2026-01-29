import java.util.Scanner;

// User-defined exception
class NegativeNumberException extends Exception {
    NegativeNumberException(String message) {
        super(message);
    }
}

class NumberProcess {

    void ProcessInput(int num) throws NegativeNumberException {
        if (num < 0) {
            throw new NegativeNumberException("number should be positive");
        } else {
            System.out.println("Double value: " + (num * 2));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        NumberProcess obj = new NumberProcess();

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        try {
            obj.ProcessInput(n);
        } catch (NegativeNumberException e) {
            System.out.println("Caught the exception");
            System.out.println("Exception occurred: " + e);
        }

        sc.close();
    }
}

