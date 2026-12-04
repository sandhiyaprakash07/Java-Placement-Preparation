import java.util.*;
public class Q10 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a three digit number: ");
        int a=sc.nextInt();
        int first=(a/100);
        int last=(a%10);
        System.out.println(first+last);

       
    }
    
}
