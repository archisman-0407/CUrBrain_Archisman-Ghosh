import java.util.*;

class Q26
{
static void even_seg(int arr[],int n)
{
    int slow=0;
    for(int fast=0;fast<n;fast++)
    {
        if(arr[fast]%2==0)
        {
            int temp=arr[fast];
            arr[fast]=arr[slow];
            arr[slow]=temp;
            slow++;
        }
    }
}

public static void main()
{  
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter number of elements");
    int n=sc.nextInt();
    int arr[]=new int[n];
    System.out.println(("Enter "+n+" elements"));
    for(int i=0;i<n;i++)
        arr[i]=sc.nextInt();
    even_seg(arr,n);
    System.out.println("Output array:");
    for(int i=0;i<n;i++)
        System.out.print(arr[i]+" ");
    sc.close();
}
}
