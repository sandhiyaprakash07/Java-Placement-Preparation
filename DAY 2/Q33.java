import java.util.*;
public class Q33 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number: ");
        int l=sc.nextInt();
        int b=sc.nextInt();
        int h=sc.nextInt();
        System.out.println(l*b*h);
        System.out.println(2*(l*b+b*h+h*l));
       

    }
    
}
