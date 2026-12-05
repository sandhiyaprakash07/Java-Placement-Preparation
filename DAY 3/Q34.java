
import java.util.*;

public class Q34 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
        int a = year % 100;
        int b = year /100;
        if (a == b) {
            System.out.println("They are equal");
        } else {
            System.out.println("They are not equal");
        }
        
        


    }
}
