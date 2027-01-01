public class PrimeFrom1to100
{
    static void main(String[] args)
    {
        System.out.println("prime number from 1 to 100");
        int num;
        for(int i=1;i<=100;i++)
        {
            if(i%2!=0 &&i%3!=0 && i!=1||i==2||i==3) {
                System.out.println("" + i);
            }
        }

    }
}
