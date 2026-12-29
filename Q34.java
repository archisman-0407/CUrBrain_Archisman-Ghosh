import java.util.Scanner;

public class Q34 {
    static int at_most(int[] readings, int limit){
        if(limit==-1) return 0;
        int left=0;
        int oddcount=0;
        int total=0;
        for(int right=0;right<readings.length;right++)
        {
            if(readings[right]%2!=0){
                oddcount++;
            }
            while(oddcount>limit){
                if(readings[left]%2!=0)
                    oddcount--;
                left+=1;
            }
            total+=right-left+1;
        }
        return total;
    }
    static int kAnomaly(int[] readings,int k){
        return at_most(readings, k)-at_most(readings, k-1);
    }
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of readings array");
        int n=sc.nextInt();
        int readings[]=new int[n];
        System.out.println("Enter readings");
        for(int i=0;i<n;i++)
            readings[i]=sc.nextInt();
        System.out.println("Enter k");
        int k=sc.nextInt();
        System.out.println("Output: "+kAnomaly(readings, k));
        sc.close();
    }
}
