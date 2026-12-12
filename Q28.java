import java.util.*;
class Q28
{
static boolean valid_path(char[] log,int n)
{
    int l=0;
    int r=n-1;
    while(l<r)
    {
        while(l<r && (log[l]!='N' && log[l]!='S' && log[l]!='W' && log[l]!='E'))
            l++;
        while(l<r && (log[r]!='N' && log[r]!='S' && log[r]!='W' && log[r]!='E'))
            r--;
        if(log[l]!=log[r])
            return false;
        l++;
        r--;
    }
    return true;
}

public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter path string");
    String s=sc.nextLine();
    char[] log=s.toCharArray();
    int n=log.length;
    System.out.println("Output: "+valid_path(log, n));
    sc.close();
}
}

