public class SwapNumberValueWithout3variable
{
    static void main(String[] args)
    {
        int  a=10, b=20;
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("A value :"+a);
        System.out.println("B value :"+b);

    }
}
