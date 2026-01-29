import java.util.Scanner;

class ArrayExceptionDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Suppose array size is 4
        int[] arr = new int[4];

        System.out.println("Enter the numbers:");

        try {
            // Intentionally going out of bounds
            for (int i = 0; i < 5; i++) {   // i goes from 0 to 4
                arr[i] = sc.nextInt();
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Exception in thread \"main\" java.lang.ArrayIndexOutOfBoundsException:4");
        }

        sc.close();
    }
}

