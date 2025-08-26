import java.util.Scanner;
public class reversenum {
    public static void main(String[]agrs){
        System.out.print("Enter the number");
        Scanner sc = new Scanner (System.in);
        int num =sc.nextInt();
       int reversenumber= 0;
        while(num != 0){
            int lastdigit = num%10;
            reversenumber = reversenumber*10+lastdigit;
            num/=10;
        }
        System.out.println(reversenumber);
    }
    
}
