import java.util.*;
public class Q19 {
    static int[] arrRev(int arr[],int s,int e){
       while(s<e){
        int temp=arr[s];
        arr[s]=arr[e];
        arr[e]=temp;
        s++;
        e--;
       }
       return arr;
    }
    static int[] rotateK(int arr[],int k){
        int n=arr.length;
        k=k%n;
        arr=arrRev(arr, 0, n-1);
        arr=arrRev(arr,0,k-1);
        arr=arrRev(arr,k,n-1);
        return arr;

    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. of elements in array");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter array elements");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter k");
        int k=sc.nextInt();
        arr=rotateK(arr, k);
        System.out.println("Output");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
    }
        sc.close();

    }
    
}
