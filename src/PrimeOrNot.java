import java.util.Scanner;

public class PrimeOrNot
{
    static void main(String[] args)
    {
        Scanner s = new Scanner(System.in);
        System.out.println(" Enter Number");
        int num=s.nextInt();

        if(num%2!=0&& num%3!=0 ||num==2||num==3)
        {
            System.out.println("prime");
        }
        else {
            System.out.println("Not prime");
        }

    }
}
