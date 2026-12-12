import java.util.*;

class Q29
{
    static boolean clickStream(String target,String stream)
    {
        int i=0;
        int j=0;
        while(i<target.length() && j<stream.length())
        {
            if(target.charAt(i)==stream.charAt(j))
                i++;
            j++;
        }
        return i==target.length();
    }

public static void main(String args[])
{
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter target string");
    String target=sc.next();
    System.out.println("Enter stream string");
    String stream=sc.next();
    System.out.println("Output: "+clickStream(target, stream));
    sc.close();
}
}
