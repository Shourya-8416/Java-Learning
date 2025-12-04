import java.util.Scanner;

class OccurrencesArray {
     public static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("Welcome to array occurances");
         int[] numArray = ArrayUtility.inputArray();
         System.out.print("Now enter the number you want to find :");
         int num = input.nextInt();
         int occurences =  noOfOccurences(numArray, num);
         System.out.println("Your no is found " + occurences + " no of times in the array");
     }

     public static int noOfOccurences( int[] numArray, int num){
         int occ = 0;
         int i =0;
         while(i< numArray.length) {
             if (numArray[i] == num) {
                 occ++;
             }
             i++;
         }
         return occ;
     }

}
