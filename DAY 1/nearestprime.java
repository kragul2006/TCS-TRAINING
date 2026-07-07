import java.util.Scanner;
public class nearestprime {
    public static boolean isprime(int n)
    {
        if(n%i==0)
        return false; 
    }
    public static void main(String[] args) {
        int n=12;
        int i=n;
        int j=n;
        while(true)
        {
            if(isprime(--i)){
                System.out.println(i);break;
            }
            else if(isprime(++j))
            {
                System.out.println(j);break;
            }
        }
}
}
