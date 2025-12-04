import java.util.Scanner;

public class Search2DArray {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to search 2D array");
        int[][] numArr = ArrayUtility.input2DArray();
        System.out.print("Enter the number you want to search : ");
        int num = input.nextInt();
        boolean isFound = search(numArr, num);
        if(isFound){
            System.out.println("Your number is found in the given Array");
        }else {
            System.out.println("Your number is not found in the array");
        }
    }

    public static boolean search(int[][] numArr, int num){
        int i = 0;
        while(i < numArr.length){
            int j = 0;
            while(j< numArr[i].length){
                if(numArr[i][j] == num){
                    return true;
                }
                j++;
            }
            i++;
        }

        return false;
    }
}
