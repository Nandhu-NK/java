import java.util.*;
public class palindrom 
{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        int power=sc.nextInt();
        int c=0;
       while(power>0)
        {
          power = power&(power-1);
          c++;
        }
       System.out.print(c);
    }
}