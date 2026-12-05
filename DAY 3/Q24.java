import java.util.*;
public class Q24 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        char ch=sc.next().charAt(0);
        String str="1234567890";
        if(ch==str.charAt(0)||ch==str.charAt(1)||ch==str.charAt(2)||ch==str.charAt(3)||ch==str.charAt(4)||ch==str.charAt(5)||ch==str.charAt(6)||ch==str.charAt(7)||ch==str.charAt(8)||ch==str.charAt(9)){
            System.out.println("It is a digit");
        }
        else{
            System.out.println("It is not a digit");
        }
        
      
    
    }
}