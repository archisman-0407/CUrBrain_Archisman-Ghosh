import java.util.*;
public class Q23 {
    static int minSum(int arr[]){
        int n=arr.length;
        int sum=0;
        int mins=Integer.MAX_VALUE;
        for(int i=0;i<n;i++)
        {
            for(int j=i;j<n;j++){
                sum+=arr[j];
                if(sum<mins){
                mins=sum;
            }
            }
            
            sum=0;
        }
        return mins;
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
        System.out.println("Output: "+minSum(arr));
        sc.close();
    }
    
}
