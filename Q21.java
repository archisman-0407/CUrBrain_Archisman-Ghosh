import java.util.*;
public class Q21 
{
    static int[] deleteOne(int arr[],int target){
        int pos=-1;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                pos=i;
                break;
            }
        }
        for(int i=pos;i<arr.length-1;i++){
            arr[i]=arr[i+1];
        }
        return arr;
    }
    public static void main(){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter no. array elements");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter your elements");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter your target element");
        int target=sc.nextInt();
        boolean flag=false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target)
            {
                flag=true;
                break;
            }
        }
        if(flag){
            arr=deleteOne(arr,target);
            for(int i=0;i<arr.length-1;i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
        else {
           for(int i=0;i<arr.length;i++){
                System.out.print(arr[i]+" ");
            }
            System.out.println();
        }
        sc.close();
    }
}
