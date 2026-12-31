import java.util.Scanner;

public class Factorial
{
    static void main(String[] args)
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter Number which you want factorial");
        int no=s.nextInt();
        int fact=1;
        for(int i=1;i<=no;i++)
        {
            fact=fact*i;

            
        }
        System.out.println("Factorial value :"+fact);


    }
}
