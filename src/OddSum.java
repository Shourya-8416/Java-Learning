import java.util.Scanner;

public class OddSum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter any no : ");
        int num = input.nextInt();
        int i = 1;
        int result = 0;
        while (i<=num){
            if(i%2 != 0){
                result+=i;
            }
            i++;
            System.out.println( +result );
        }

    }
}
