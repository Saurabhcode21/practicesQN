import java.util.*;
public class F10palindrome {
    public static void main(String[] args){
        System.out.print("enter the number");
        Scanner sc = new Scanner(System.in);
        int number = sc.nextInt();
        int temp = number;
        int rev = 0;
        while(temp != 0){
            int lastdigit = temp% 10;
            rev = rev*10 + lastdigit;
            temp = temp/10;
        }
        System.out.println(rev);
        if(number == rev){
            System.out.println(" number is palindrome ");
        }else{
            System.out.println("no is not palindrome");
        }
        
    }
}
