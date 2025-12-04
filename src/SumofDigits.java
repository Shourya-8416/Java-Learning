import java.util.Scanner;

public class SumofDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the integer digit no : ");
        int num = input.nextInt();
        int sum = sumofDigits(num);
        System.out.println("Sum of digits is : " +sum);

    }

    public static int sumofDigits (int num) {
        int sum = 0;
        while (num > 0) {
           sum += num % 10;
           num /= 10;
        }
        return sum;
    }
}


