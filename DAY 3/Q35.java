
import java.util.*;

public class Q35 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
        int year1 = sc.nextInt();
        int a=year%10;
        int b=year1%10;
        if(a==b){
            System.out.println("Same digit");
        }
        else{
            System.out.println("Not Same digit");
        }


    }
}
