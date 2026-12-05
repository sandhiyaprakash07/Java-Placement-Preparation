import java.util.*;
public class Q8 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt();
        int a=(n1%10);
        
        if(a%3==0){
            System.out.println("Last digit is divisible by 3");
        }
        else{
            System.out.println("Last digit is not divisible by 3");
        }
    }
}