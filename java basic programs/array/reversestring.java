import java.util.*;
public class Main
{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String[] arr=s.split(" ");
        String s1= "";
        for(String i:arr)
        {
             System.out.println(i);
        }
        for(int i=s.length()-1;i>=0;i--)

        {
         s1=s1+s.charAt(i);
        }
         System.out.println(s1);
        
    }
}
