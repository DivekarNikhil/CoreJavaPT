import java.util.Scanner;

public class PalindromNum
{
    static void main(String[] args)
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter Number");
        int num=s.nextInt();
        int st=num,rev=0,rem;
       while (st!=0)
       {
           rem=st%10;
           rev=rev*10+rem;
           st=st/10;
       }
        if(num==rev)
        {
            System.out.println("Number Is palindrome");
        }
        else {
            System.out.println("Not palindrome");
        }
    }
}
