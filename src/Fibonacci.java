public class Fibonacci
{
    static void main(String[] args)
    {
        int a=0,b=1,c;
        for(int j=1;j<=8;j++)
        {
            c=a+b;
            a=b;
            b=c;
            System.out.println(""+c);
        }

    }
}
