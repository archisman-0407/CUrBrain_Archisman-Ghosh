import java.util.Scanner;

public class Q32 {
    static int vowelCount(String s,int k){
        int curr=0;
        for(int i=0;i<k;i++){
            if(s.charAt(i)=='a' || s.charAt(i)=='e' || s.charAt(i) == 'i' || s.charAt(i)=='o' || s.charAt(i)=='u'){
                curr++;
            }
        }
        int max=curr;
        for(int i=k;i<s.length();i++){
            if(s.charAt(i)=='a' || s.charAt(i)=='e' || s.charAt(i) == 'i' || s.charAt(i)=='o' || s.charAt(i)=='u'){
                curr++;
            }
            if(s.charAt(i-k)=='a' || s.charAt(i-k)=='e' || s.charAt(i-k) == 'i' || s.charAt(i-k)=='o' || s.charAt(i-k)=='u'){
                curr--;
            }
            if(curr>max)
                max=curr;
        }
        return max;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your string");
        String s=sc.next();
        System.out.println("Enter k");
        int k=sc.nextInt();
        System.out.println("Output: "+vowelCount(s, k));
        sc.close();
    }
}
