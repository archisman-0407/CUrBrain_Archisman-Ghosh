import java.util.Scanner;

public class Q33 {
    static int logStreak(String logs,int max_errors){
        int left=0;
        int errorCount=0;
        int maxlen=0;
        int currlen=0;
        for(int right=0;right<logs.length();right++){
            if(logs.charAt(right)=='E'){
                errorCount++;
            }
            while(errorCount>max_errors){
                if(logs.charAt(left)=='E')
                    errorCount-=1;
                left+=1;
            }
            currlen=right-left+1;
            if(currlen>maxlen)
                maxlen=currlen;
        }
        return maxlen;
    }
     public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your logs string");
        String logs=sc.next();
        System.out.println("Enter maximum errors");
        int max=sc.nextInt();
        System.out.println("Output: "+logStreak(logs,max));
        sc.close();
    }
    
}
