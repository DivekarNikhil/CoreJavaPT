import java.util.Scanner;

public class LeapYear
{
    static void main(String[] args)
    {
        Scanner y= new Scanner(System.in);
        System.out.println("Enter Year");
        int a=y.nextInt();
        if(a%4==0)
        {
            System.out.println(" This is leap Year :"+a);
        }
        else
        {
            System.out.println("This is not a leap Year : "+a);

        }


    }
}
