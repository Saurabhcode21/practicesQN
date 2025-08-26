import java.util.*;
public class F11checkprimeno {
public static void main(String[]agrs){
    System.out.print("Enter the no: ");
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    if(n%2==0){
        System.out.print("number is prime: "+ n);
    }else{
        System.out.print("number is not prime: "+n);
    }
}    
}
