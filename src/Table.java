import java.util.Scanner;

public class Table
{
    static void main(String[] args)
    {
        Scanner s=new Scanner(System.in);
        System.out.println("Enter The Number which you want table");
        int a=s.nextInt();
        for (int i=1;i<=10;i++)
        {
            System.out.println( a+"*"+i+"="+a*i);
        }

    }
}
