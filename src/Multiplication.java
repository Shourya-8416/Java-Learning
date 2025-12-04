import java.util.Scanner;

public class Multiplication {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter any no : ");
        int num = input.nextInt();
        int i = 1;
        while (i<=10) {
            int result = i * num;
            i++;
            System.out.println(  +result);
        }
    }
}
