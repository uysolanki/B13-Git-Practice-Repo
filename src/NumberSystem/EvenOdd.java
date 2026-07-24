import java.util.*;

public class EvenOdd {

	public static void main(String args[]) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter ther Number:");
		int Num = sc.nextInt();

		if(Num % 2 == 0) {

			System.out.println("The Given Number Is Even");

		} else {

			System.out.println("The Given Number Is Odd");

		}

	}

}
