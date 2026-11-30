import java.util.Scanner;

public class Q24 {
    static int minLen(int arr[],int target){
        int n=arr.length;
        int sum=0;
        int len=0;
        int minlen=Integer.MAX_VALUE;
        for(int i=0;i<n;i++)
        {
            for(int j=i;j<n;j++){
                sum+=arr[j];
                len++;
                if(sum>=target){
                    if(len<minlen){
                        minlen=len;
                    }
            }
            }
            sum=0;
            len=0;
        }
        if (minlen==Integer.MAX_VALUE) return 0;
        return minlen;
    }
      public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. array elements");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter your elements");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter target value");
        int t=sc.nextInt();
        System.out.println("Output: "+minLen(arr,t));
        sc.close();
    }
    
}
    

