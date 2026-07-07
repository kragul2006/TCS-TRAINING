import java.util.Scanner;
public class arrange01 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int a= sc.nextInt();
        int ar[]= new int[a];
        for(int i=0;i<a;i++)
        {
            ar[i]=sc.nextInt();
        }
        for(int i=0;i<a;i++)
        {
            if(ar[i]==0)
            {
                System.out.print(ar[i]);
            }
        }
        for(int i=0;i<a;i++)
        {
            if(ar[i]==1)
            {
                System.out.print(ar[i]);
            }
        }
    }
}