import java.util.Scanner;

public class Q30 {
    static void sorted_squares(int arr[],int n)
    {
        int[] res=new int[n];
        int l=0;
        int r=n-1;
        int pos=n-1;
        while(l<=r)
        {
            int ls=arr[l]*arr[l];
            int rs=arr[r]*arr[r];
            if(ls<rs)
            {
                res[pos--]=rs;
                r--;
            }
            else if(ls>rs)
            {
                res[pos--]=ls;
                l++;
            }
            else
            {
                res[pos--]=ls;
                l++;
                r--;
            }
        }
        System.out.println("Output: ");
        for(int i=0;i<n;i++)
            System.out.print(res[i]+" ");
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. of elements");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter "+n+" elements");
        for(int i=0;i<n;i++)
            arr[i]=sc.nextInt();
        sorted_squares(arr, n);
        sc.close();
    }
}
