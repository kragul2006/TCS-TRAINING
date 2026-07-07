import java.util.Scanner;
public class maxarr {
    public static void main(String[] args){
    Scanner sc= new Scanner(System.in);
    System.out.println("enter number of elements:");
    int a=sc.nextInt();
    int arr[]=new int[a];
    int max=0;
    int min=arr[0];
    for(int i=0;i<a;i++)
    {
        arr[i]=sc.nextInt();
        if(arr[i]>max){
            max=arr[i];
        }
        if(arr[i]<min){
            min=arr[i];
        }
    }   
    System.out.println(max);
    System.out.println(min);
}
}