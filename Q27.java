import java.util.*;
public class Q27 {
    static boolean book_budget(int arr[],int n,int budget)
    {
        int left=0;
        int right=n-1;
        int current=0;
        while(left<right)
        {
            current=arr[left]+arr[right];
            if(current<budget)
                left++;
            else if(current>budget)
                right--;
            if(current==budget)
                break;
        }
        return current==budget;
    }

public static void main()
{  
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter number of prices");
    int n=sc.nextInt();
    int arr[]=new int[n];
    System.out.println(("Enter "+n+" prices"));
    for(int i=0;i<n;i++)
        arr[i]=sc.nextInt();
    Arrays.sort(arr);
    System.out.println("Enter your budget");
    int b=sc.nextInt();
    System.out.println("Output: "+book_budget(arr,n,b));
    
    sc.close();
}
}
    