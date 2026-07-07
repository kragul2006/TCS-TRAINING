import java.util.Scanner;
public class anagram {
    public static void main(String[] args) {
        Scanner dc= new Scanner(System.in);
        String a= dc.nextLine();
        String b= dc.nextLine();
        String ana="";
        for (int i =0; i < a.length(); i++) {
            for(int j=0;j<b.length();j++)
            {
                if(b.charAt(j)==a.charAt(i)){
                    ana=ana+b.charAt(j);
                    break;
                }
            }
        }
        if(ana.equals(a)){
            System.out.println("anagram");
        }
        else{
            System.out.println("not anagram");
        }
    }
}