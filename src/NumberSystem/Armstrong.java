import java.util.*;

public class Armstrong {

	public static int checkArmstrong(int num) {

		int sum = 0;

		while(num > 0) {
			int rem = num % 10;
			sum += (rem * rem * rem);
			num = num / 10;
		}

		return sum;
	}

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number");

		int num = sc.nextInt();
	//      int backup = num;
	//	int sum = 0;

	/*	while(num > 0) {

			int rem = num % 10;
			sum += (rem * rem * rem);
			num = num / 10;

		}
	*/
                int result = checkArmstrong(num);

		if(result == num) {
			System.out.println("The Given Number Is Armstrong");
		} else {
			 System.out.println("The Given Number Is Not Armstrong");
		}

	}
}
