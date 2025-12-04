public class PalindromeArray {
    public static void main(String[] args) {
        System.out.println("Welcome to Palindrome check");
        int[] numArr = ArrayUtility.inputArray();
        boolean isPalindrome = isPalindrome(numArr);
        if(isPalindrome){
            System.out.println("Given Array is a Palindrome Array");
        }else {
            System.out.println("Given Array is not a Palindrome Array");
        }
    }

    public static boolean isPalindrome(int[] numArr){
        int i = 0;
        while(i < numArr.length/2){
            if(numArr[i] != numArr[numArr.length-1-i]){
               return false;
            }
            i++;
        }
        return true;
    }
}
