import java.util.*;
public class Q16 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        if(a%2==0 && a%5==0 && !(a%8==0)){
            System.out.println("Divisible by both 2 and 5 and not divisible by 8");
        }
        else{
            System.out.println("Not divisible by both 2 and 5");
        }
      
    
    }
}