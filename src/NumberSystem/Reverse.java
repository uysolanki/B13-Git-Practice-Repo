import java.util.*;

public class Reverse {

	public static int reverseNumber(int num) {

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

	//	int reverse = 0;

	/*	while(num > 0) {
			int rem = num % 10;
			reverse = reverse * 10 + rem;
			num = num / 10;
	        }
	*/	
		int result = reverseNumber(num);
		System.out.println(result);
	}
}
