import java.util.*;
public class F9reverse {
    public static void main(String[]args){
        System.out.print("Enter the number:  ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int rev = 0;
             
        while(num != 0){
            int rem = num%10;
            rev = rev*10+rem;
            num/=10;
        }
        System.out.println("reverse number is: " +rev);
    }
}