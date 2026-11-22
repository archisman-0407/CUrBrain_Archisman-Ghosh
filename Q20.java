import java.util.*;
public class Q20 {
    static int[] sumArr(int arr[]){
        int rightSum=0;
        for(int i=arr.length-1;i>=0;i--){
            int currentVal=arr[i];
            arr[i]=rightSum;
            rightSum+=currentVal;
        }
        return arr;
    }

public static void main()
{
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter no. of elements in array");
    int n=sc.nextInt();
    int arr[]=new int[n];
    System.out.println("Enter array elements");
    for(int i=0;i<n;i++){
        arr[i]=sc.nextInt();
    }
    arr=sumArr(arr);
    System.out.println("Output");
    for(int i=0;i<n;i++){
        System.out.print(arr[i]+" ");
    }
    sc.close();
}
}
