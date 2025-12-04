import java.util.Scanner;

public class array {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] myArr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
        printArrayElements(myArr);
        //int sum = printArrayElements(myArr);
    }

    public static int printArrayElements(int[] arr) {
        int index = 0;
        while (index < arr.length) {
            System.out.println(arr[index]);
            index++;
        }
        return arr[index];
    }
}