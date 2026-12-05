
import java.util.*;

public class Q22 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        char ch = sc.next().charAt(0);

        if (Character.isDigit(ch)) {
            System.out.println("It is a digit");
        }
        else if (ch >= 'a' && ch <= 'z') {
            System.out.println("It is a lowercase alphabet");
        }
        else if (ch >= 'A' && ch <= 'Z') {
            System.out.println("It is an uppercase alphabet");
        }
        else {
            System.out.println("It is a special symbol");
        }
    }
}
