import java.util.*;
public class F8countNum {
    public static void main(String[]args){
        System.out.print("Enter the Number: ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

       int len = 0;
       while( num != 0){
        int x = num%10;
        num = num/10;
        len = len +1;

        
    } 
    System.out.println("number of the digit is: "+len);
        
    }
}
