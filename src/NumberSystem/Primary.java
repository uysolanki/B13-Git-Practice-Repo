import java.util.*;

public class Primary {

	public static int checkPrimary(int num) {

		if(num <= 1) {
			return 0;
		} else {
			for(int i = 2; i <= Math.sqrt(num); i++) {
				if(num % i == 0) {
					return 0;
				}
			}
		}
		return 1;
	}

	public static void main(String args[]) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number:");
       
	       	int num = sc.nextInt();
		int result = checkPrimary(num);
		/*boolean isPrime = true;

        	if (num <= 1) {
			
			isPrime = false;
        
		} else {
			
			for (int i = 2; i <= Math.sqrt(num); i++) {
				
				if (num % i == 0) {
					
					isPrime = false;
					break;
				}
			}
		}*/

		if (result == 1) {
			
			System.out.println("The Given Number Is Prime");
		
		} else {
			
			System.out.println("The Given Number Is Not Prime");
		}

	}

}
