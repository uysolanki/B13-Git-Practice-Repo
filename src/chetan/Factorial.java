import java.util.*;
class Factorial
{
    public static void main(String args[])
    {
       Scanner sc=new Scanner(System.in);
       System.err.println("enter a nmuber to get factorial");
       int num=sc.nextInt();
       System.out.println("factorial of number is "+factorial(num));
    
    }

    public static int  factorial(int num)
    {
        int factorial=1;
        for(int i=num;i>=1;i--)
        {
            factorial=factorial*i;
            
        }
        return factorial;
    }
}