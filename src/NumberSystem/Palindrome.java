import java.util.*;

public class Palindrome {

        public static int checkPalindrome(int num) {

                int reverse = 0;

                while(num > 0) {
                        int rem = num % 10;
                        reverse = reverse * 10 + rem;
                        num = num / 10;
                }

                return reverse;
        }

        public static void main(String args[]) {

                Scanner sc = new Scanner(System.in);
                System.out.println("Enter the Number");

                int num = sc.nextInt();
         //     int backup = num;
         //     int reverse = 0;

         /*       while(num > 0) {

                        int rem = num % 10;
                        reverse = reverse * 10 + rem;
                        num = num / 10;

                }
        */
                int result = checkPalindrome(num);

                if(result == num) {
                        System.out.println("The Given Number Is Palindrome");
                } else {
                         System.out.println("The Given Number Is Not Palindrome");
                }

        }
}
