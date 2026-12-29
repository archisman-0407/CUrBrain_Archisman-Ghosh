import java.util.*;
public class Q31 {
    static float serverLoad(int[] loads, int k){
        int currentSum=0;
        for(int i=0;i<k;i++){
            currentSum+=loads[i];
        }
        int maxsum=currentSum;
        for(int i=k;i<loads.length;i++){
            int incoming=loads[i];
            int outgoing=loads[i-k];
            currentSum=currentSum+incoming-outgoing;
            if(currentSum>maxsum){
                maxsum=currentSum;
            }
        }
        return (float)maxsum/k;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of loads array");
        int n=sc.nextInt();
        int loads[]=new int[n];
        System.out.println("Enter loads");
        for(int i=0;i<n;i++)
            loads[i]=sc.nextInt();
        System.out.println("Enter k");
        int k=sc.nextInt();
        System.out.println("Output: "+serverLoad(loads, k));
        sc.close();
    }
}
