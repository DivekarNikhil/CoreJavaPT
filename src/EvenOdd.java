import java.util.Scanner;

public class EvenOdd
{
    static void main(String[] args)
    {
        Scanner s =new Scanner(System.in);

        System.out.println(" Enter Ther Number");
        int a=s.nextInt();
        if(a%2==0)
        {
            System.out.println("Even : "+a);
        }
        else {
            System.out.println("Odd Number :"+a);
        }

    }
}
