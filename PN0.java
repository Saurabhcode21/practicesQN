import java.util.*;
public class PN0 {
    public static void main(String[]args){
        System.out.print("enter the numbers");
        Scanner sc = new Scanner(System.in);
        int n =sc.nextInt();

        if(0<n){
            System.out.print("Number is positive");
        }else if(0>n){
            System.out.print("no is negetive");
        }else{
            System.out.print("no is zero");
        }
    }
}
