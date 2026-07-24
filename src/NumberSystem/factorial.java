import java.util.*;

public class factorial {

	public static int calculateFactorial(int num) {

		int fact = 1;

		while(num == 0 || num == 1) {

			return 1;

		}
		
		return num * calculateFactorial(num - 1);
	}

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number");

		int num = sc.nextInt();

	/*	int fact = 1;

		for(int i = 1; i <= num; i++) {

			fact *= i;
		}
*/              
		int result = calculateFactorial(num);
		System.out.println(result);

	}
}



	/*

	      BigInteger fact = BigInteger.ONE;
	      
	      for (int i = 1; i <= num; i++) {
	      
	               fact = fact.multiply(BigInteger.valueOf(i));
	      }
Your output is 0 because of integer overflow.

In Java:

int can store values only up to 2,147,483,647.
104! is an enormous number (about 1.03 × 10^166), which is far larger than an int or even a long can hold.

Even:

13! does not fit in an int.
21! does not fit in a long.
Why did you get 0?

As the multiplication continues, the int value overflows. Java does not throw an error for integer overflow—it wraps around according to two's complement arithmetic. Depending on the intermediate values, it can eventually become 0.

Limits
Data Type	Maximum Factorial It Can Store
int	12!
long	20!
BigInteger	Unlimited (limited only by memory)
*/
