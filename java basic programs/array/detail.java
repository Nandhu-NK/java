import java.util.*;
public class Main
{
    public static void main(String[]args)
    {
        Scanner sc=new Scanner(System.in);
        int n=8;
        int []arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int total=0;
        int max=0;
        int min=0;
        for(int i=0;i<arr.length;i++)
        {
            if(arr[i]>max)
            {
                max=arr[i];
            }
        }
         for(int i=0;i<arr.length;i++)
         {
            if(arr[i]<min)
            {
                min=arr[i];
             }
             total=total+arr[i];
        }
        int avg =total/n;
             System.out.println("lowest"+" "+min);
            System.out.println("high"+" "+max);
            System.out.println("total"+" "+total);
            System.out.println("avg"+" "+avg);
    }
}
