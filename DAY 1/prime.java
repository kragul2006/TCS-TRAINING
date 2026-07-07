import java.util.Scanner;
public class prime {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=3;i<n;i++)
        {
            if(n%i==0)
        {
            System.out.println(n +"not a prime");
            break;
        }
        else {
            System.out.println(n +" is prime");
            break;
        }
    }
    }
}

/*
for(int i=2;i*i<=n;i++){
if(n%i==0)
{
sop(not a prime);
}
}
 */