public class FibonacciRecursion
{
    static int a=0,b=1,c;
    static void main(String[] args)
    {
        FibonacciRecursion f=new FibonacciRecursion();
        System.out.println(a+"\n"+b);
        f.show(10);


    }
    void show(int i)
    {
      if(i>=1)
      {
          c=a+b;
          System.out.println(""+c);

          a=b;
          b=c;
          show(i-1);
      }
    }



}
