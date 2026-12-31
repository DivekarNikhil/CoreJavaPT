public class ReverseString
{
    static void main(String[] args)
    {
        String name="Nikhil";
        String rev="";
        int leng=name.length();
        for (int i=leng-1; i>=0;i--)
        {
            rev=rev+name.charAt(i);

        }
        System.out.println("Reverse String -> "+rev);


    }
}
