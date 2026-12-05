import java.util.*;
public class Q18 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a>=0 && a<=9){
            System.out.println("1 digit number");
        }
        else if(a>=10 && a<=99){
            System.out.println("2 digit number");
        }
        else{
            System.out.println("3 digit number");
        }
      
    
    }
}