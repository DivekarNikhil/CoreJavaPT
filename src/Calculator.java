import java.util.Scanner;

public class Calculator
{
    static void main(String[] args)
    {
        String yn;
        do {
            Scanner s = new Scanner(System.in);
            System.out.println("Enter First Number");
            int a = s.nextInt();
            System.out.println("Enter Second Number");
            int b = s.nextInt();
            System.out.println("Enter your choice");
            System.out.println("1 Addition \n 2 Multiplication \n 3 Substraction \n 4 Division");
            int d;
            int ch = s.nextInt();
            switch (ch) {
                case 1:
                    d = a + b;
                    System.out.println("Addtion :" + d);
                    break;
                case 2:
                    d = a * b;
                    System.out.println("Multiplication" + d);
                    break;
                case 3:
                    d = a - b;
                    System.out.println("Substraction" + d);
                    break;
                case 4:
                    d = a / b;
                    System.out.println("Substraction" + d);
                    break;
                default:
                    System.out.println("Please Enter valid option");


            }
            System.out.println("  Do you want to countinue Yes press y or no press n");
            yn=s.next();

        }while(yn.equals("Y")||yn.equals("y"));

    }
}
