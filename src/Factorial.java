import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter any number: ");
        int num = input.nextInt();
        int result = 1;
        while (num > 1) {
            result *= num; // Multiply result by num in each iteration
            num--;

        }
        System.out.println( + result);
    }
}

