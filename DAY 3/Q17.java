import java.util.*;
public class Q17 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        int a=(n1%10);
        int b=(n2%10);
        if(a==b){
            System.out.println("Same last digit");
        }
        else{
            System.out.println("Different last digits");
        }
    }
}